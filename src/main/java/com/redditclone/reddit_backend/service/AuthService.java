package com.redditclone.reddit_backend.service;


import tools.jackson.databind.ObjectMapper;
import com.redditclone.reddit_backend.dtos.Auth.*;
import com.redditclone.reddit_backend.entity.Role;
import com.redditclone.reddit_backend.entity.User;
import com.redditclone.reddit_backend.exception.BadRequestException;
import com.redditclone.reddit_backend.repository.UserRepository;
import com.redditclone.reddit_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;
  private final EmailService emailService;
  private final StringRedisTemplate redisTemplate;
  private final ObjectMapper objectMapper;

  private static final String PENDING_USER_PREFIX = "pending_user:";
  private static final String OTP_PREFIX = "otp:";
  private static final Duration EXPIRATION = Duration.ofMinutes(15);

  public RegisterResponse register(RegisterRequest request) {
    String email = request.getEmail().toLowerCase();

    // 1. التأكد إن الإيميل والـ Username مش موجودين في قاعدة البيانات
    if (userRepository.existsByEmail(email)) {
      throw new BadRequestException("Email already in use");
    }

    if (userRepository.existsByUsername(request.getUsername())) {
      throw new BadRequestException("Username already taken");
    }

    // 2. تشفير الباسورد قبل الحفظ في Redis
    String encodedPassword = passwordEncoder.encode(request.getPassword());

    // 3. توليد كود مكون من 6 أرقام
    String code = String.format("%06d", ThreadLocalRandom.current().nextInt(0, 1_000_000));

      // 4. حفظ بيانات اليوزر المؤقتة والـ OTP في Redis لمدة 15 دقيقة
      PendingUser pendingUser = new PendingUser(request.getUsername(), email, encodedPassword);
      redisTemplate.opsForValue().set(PENDING_USER_PREFIX + email, objectMapper.writeValueAsString(pendingUser), EXPIRATION);
      redisTemplate.opsForValue().set(OTP_PREFIX + email, code, EXPIRATION);

      // 5. إرسال الإيميل
    emailService.sendVerificationCode(email, code);

    return RegisterResponse.builder()
            .message("Registration initiated. Please verify your email within 15 minutes.")
            .email(email)
            .build();
  }

  @Transactional
  public void verifyEmail(VerifyEmailRequest request) {
    String email = request.getEmail().toLowerCase();

    // 1. التحقق من وجود الـ OTP وصحته
    String storedOtp = redisTemplate.opsForValue().get(OTP_PREFIX + email);
    if (storedOtp == null || !storedOtp.equals(request.getCode())) {
      throw new BadRequestException("Invalid or expired verification code");
    }

    // 2. جلب بيانات اليوزر المؤقتة من Redis
    String pendingUserJson = redisTemplate.opsForValue().get(PENDING_USER_PREFIX + email);
    if (pendingUserJson == null) {
      throw new BadRequestException("Registration session expired. Please register again.");
    }

      PendingUser pendingUser = objectMapper.readValue(pendingUserJson, PendingUser.class);

      // 3. إنشاء اليوزر وحفظه في PostgreSQL لأول مرة
      User user = User.builder()
              .username(pendingUser.getUsername())
              .email(pendingUser.getEmail())
              .password(pendingUser.getPassword()) // الباسورد مشفر جاهز
              .role(Role.USER)
              .emailVerified(true)
              .build();

      userRepository.save(user);

      // 4. مسح البيانات المؤقتة من Redis
      redisTemplate.delete(OTP_PREFIX + email);
      redisTemplate.delete(PENDING_USER_PREFIX + email);

  }

  public void resendVerificationCode(String email) {
    email = email.toLowerCase();

    // التأكد من وجود جلسة تسجيل معلقة لليوزر في Redis
    Boolean hasPending = redisTemplate.hasKey(PENDING_USER_PREFIX + email);
    if (Boolean.FALSE.equals(hasPending)) {
      throw new BadRequestException("No pending registration found or session expired. Please register again.");
    }

    // توليد كود جديد وتحديث مدة الـ 15 دقيقة
    String newCode = String.format("%06d", ThreadLocalRandom.current().nextInt(0, 1_000_000));
    redisTemplate.opsForValue().set(OTP_PREFIX + email, newCode, EXPIRATION);

    emailService.sendVerificationCode(email, newCode);
  }

  @Transactional
  public AuthResponse login(LoginRequest request) {
    User user = userRepository
            .findByEmail(request.getEmail().toLowerCase())
            .orElseThrow(() -> new BadRequestException("Invalid email or password"));

    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );

    String accessToken = jwtService.generateAccessToken(user);

    return buildAuthResponse(user, accessToken);
  }

  private AuthResponse buildAuthResponse(User user, String accessToken) {
    return AuthResponse.builder()
            .accessToken(accessToken)
            .username(user.getUsername())
            .email(user.getEmail())
            .build();
  }
}
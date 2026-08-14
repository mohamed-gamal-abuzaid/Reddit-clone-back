package com.redditclone.reddit_backend.controller;

import com.redditclone.reddit_backend.dtos.Auth.*;
import com.redditclone.reddit_backend.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Auth", description = "Authentication endpoints")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @Operation(summary = "Register a new user")
  @PostMapping("/register")
  public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.ok(authService.register(request));
  }

  @Operation(summary = "Login with email and password")
  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    return ResponseEntity.ok(authService.login(request));
  }

  @Operation(summary = "Verify email with code")
  @PostMapping("/verify-email")
  public ResponseEntity<?> verifyEmail(@Valid @RequestBody VerifyEmailRequest request) {
    authService.verifyEmail(request);
    return ResponseEntity.ok(Map.of("message", "Email verified and account created successfully"));
  }

  @Operation(summary = "Resend verification code to email")
  @PostMapping("/resend-verification")
  public ResponseEntity<Map<String, String>> resendVerification(@RequestParam String email) {
    authService.resendVerificationCode(email);
    return ResponseEntity.ok(Map.of("message", "Verification code sent successfully"));
  }

  @Operation(summary = "Logout the current user")
  @PostMapping("/logout")
  public ResponseEntity<Void> logout() {
    return ResponseEntity.noContent().build();
  }
}
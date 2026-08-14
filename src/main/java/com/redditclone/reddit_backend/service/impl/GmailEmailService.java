package com.redditclone.reddit_backend.service.impl;


import com.redditclone.reddit_backend.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class GmailEmailService implements EmailService {

    private final JavaMailSender mailSender;
    private final String fromEmail;

    public GmailEmailService(
            JavaMailSender mailSender,
            @Value("${spring.mail.username}") String fromEmail
    ) {
        this.mailSender = mailSender;
        this.fromEmail = fromEmail;
    }

    @Override
    public void sendVerificationCode(String to, String code) {

        try {

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(to);

            helper.setSubject("RedditClone - Email Verification");

            helper.setText(
                    buildPlainTextEmail(code),
                    buildHtmlEmail(code)
            );

            mailSender.send(message);

        } catch (MessagingException ex) {

            throw new IllegalStateException(
                    "Failed to send verification email",
                    ex
            );
        }
    }

    private String buildPlainTextEmail(String code) {

        return """
                Welcome to RedditClone!

                Your email verification code is:

                %s

                This code expires in 15 minutes.

                If you did not create this account, you can safely ignore this email.
                """.formatted(code);
    }

    private String buildHtmlEmail(String code) {

        String safeCode = escapeHtml(code);

        return """
                <!doctype html>
                <html lang="en">

                <head>
                    <meta charset="UTF-8">

                    <meta
                        name="viewport"
                        content="width=device-width, initial-scale=1.0"
                    >

                    <style>

                        body {
                            margin: 0;
                            padding: 0;
                            background-color: #f6f7f8;
                            font-family:
                                'Segoe UI',
                                Tahoma,
                                Geneva,
                                Verdana,
                                sans-serif;
                        }

                        .container {
                            max-width: 600px;
                            margin: 40px auto;
                            background-color: #ffffff;
                            border: 1px solid #edeff1;
                            border-radius: 12px;
                            overflow: hidden;
                        }

                        .header {
                            background-color: #ffffff;
                            padding: 30px;
                            text-align: center;
                            border-bottom: 1px solid #edeff1;
                        }

                        .logo {
                            color: #ff4500;
                            font-size: 28px;
                            font-weight: 800;
                        }

                        .content {
                            padding: 40px;
                            text-align: center;
                            color: #555555;
                        }

                        .title {
                            color: #1a1a1b;
                            font-size: 22px;
                            font-weight: 700;
                            margin-bottom: 10px;
                        }

                        .description {
                            font-size: 15px;
                            line-height: 1.6;
                        }

                        .code-label {
                            font-size: 12px;
                            text-transform: uppercase;
                            letter-spacing: 2px;
                            color: #878a8c;
                            margin-top: 30px;
                        }

                        .code-box {
                            display: inline-block;
                            padding: 18px 30px;
                            background-color: #f6f7f8;
                            border: 2px solid #ff4500;
                            border-radius: 10px;
                            color: #1a1a1b;
                            font-family: 'Courier New', monospace;
                            font-size: 38px;
                            font-weight: 800;
                            letter-spacing: 8px;
                            margin: 15px 0;
                        }

                        .warning {
                            font-size: 13px;
                            color: #878a8c;
                            margin-top: 25px;
                        }

                        .footer {
                            padding: 20px;
                            text-align: center;
                            font-size: 12px;
                            color: #878a8c;
                            background-color: #f6f7f8;
                            border-top: 1px solid #edeff1;
                        }

                    </style>

                </head>

                <body>

                    <div class="container">

                        <div class="header">

                            <div class="logo">
                                RedditClone
                            </div>

                        </div>

                        <div class="content">

                            <div class="title">
                                Verify your email
                            </div>

                            <p class="description">
                                Thanks for joining RedditClone!
                                Please use the verification code below
                                to verify your email address.
                            </p>

                            <div class="code-label">
                                Verification Code
                            </div>

                            <div class="code-box">
                                %s
                            </div>

                            <p class="description">
                                Enter this code in RedditClone to
                                complete your registration.
                            </p>

                            <p class="warning">
                                This code expires in 15 minutes.
                                If you did not create this account,
                                you can safely ignore this email.
                            </p>

                        </div>

                        <div class="footer">
                            © 2026 RedditClone. All rights reserved.
                        </div>

                    </div>

                </body>

                </html>
                """.formatted(safeCode);
    }

    private String escapeHtml(String value) {

        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
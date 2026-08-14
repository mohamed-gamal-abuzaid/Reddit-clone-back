package com.redditclone.reddit_backend.service;

public interface EmailService {

    void sendVerificationCode(String to, String code);

}
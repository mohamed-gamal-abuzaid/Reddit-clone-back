package com.redditclone.reddit_backend.dtos.Auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PendingUser {
    private String username;
    private String email;
    private String password;
}
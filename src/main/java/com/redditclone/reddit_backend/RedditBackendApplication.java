package com.redditclone.reddit_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
public class RedditBackendApplication {

  public static void main(String[] args) {
    SpringApplication.run(RedditBackendApplication.class, args);
  }
}

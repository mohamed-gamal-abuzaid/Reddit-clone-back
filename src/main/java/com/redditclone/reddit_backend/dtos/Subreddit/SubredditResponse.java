package com.redditclone.reddit_backend.dtos.Subreddit;

import com.redditclone.reddit_backend.entity.User;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubredditResponse {
  private Long id;
  private String name;
  private String description;
  private String avatarUrl;
  private String bannerUrl;
  private Long creatorId;
  private Integer membersCount;
  private Integer postsCount;
  private LocalDateTime createdAt;
}

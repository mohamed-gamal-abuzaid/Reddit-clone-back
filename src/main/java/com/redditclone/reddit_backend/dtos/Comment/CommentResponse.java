package com.redditclone.reddit_backend.dtos.Comment;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentResponse {
  private Long id;

  private String body;

  private String author;

  private Long postId;

  private Long parentCommentId;

  private Integer voteScore;

  private LocalDateTime createdAt;

  private LocalDateTime updatedAt;
}

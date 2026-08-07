package com.redditclone.reddit_backend.dtos.Search;

import com.redditclone.reddit_backend.dtos.Post.PostResponse;
import com.redditclone.reddit_backend.dtos.Subreddit.SubredditResponse;
import com.redditclone.reddit_backend.dtos.User.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponse {

    private List<PostResponse> posts;

    private List<SubredditResponse> subreddits;

    private List<UserResponse> users;

}
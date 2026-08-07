package com.redditclone.reddit_backend.service;

import com.redditclone.reddit_backend.dtos.Post.PostResponse;
import com.redditclone.reddit_backend.dtos.Search.SearchResponse;
import com.redditclone.reddit_backend.dtos.Subreddit.SubredditResponse;
import com.redditclone.reddit_backend.dtos.User.UserResponse;
import com.redditclone.reddit_backend.entity.Post;
import com.redditclone.reddit_backend.entity.Subreddit;
import com.redditclone.reddit_backend.entity.User;
import com.redditclone.reddit_backend.exception.BadRequestException;
import com.redditclone.reddit_backend.repository.PostRepository;
import com.redditclone.reddit_backend.repository.SubredditRepository;
import com.redditclone.reddit_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final SubredditRepository subredditRepository;
    private final TrendingService trendingService;
    private final RedisTemplate<String, Object> redisTemplate;

    private static final String SEARCH_CACHE_PREFIX = "search_cache::";

    public SearchResponse search(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new BadRequestException("Keyword cannot be null or empty");
        }

        String cleanKeyword = keyword.trim().toLowerCase();

        trendingService.increaseSearchCount(cleanKeyword);

        String cacheKey = SEARCH_CACHE_PREFIX + cleanKeyword;
        SearchResponse cachedResponse = (SearchResponse) redisTemplate.opsForValue().get(cacheKey);

        if (cachedResponse != null) {
            return cachedResponse;
        }

        SearchResponse searchResponse = SearchResponse.builder()
                .posts(searchPosts(cleanKeyword))
                .users(searchUsers(cleanKeyword))
                .subreddits(searchSubreddits(cleanKeyword))
                .build();

        redisTemplate.opsForValue().set(cacheKey, searchResponse, 10, TimeUnit.MINUTES);

        return searchResponse;
    }

    private List<PostResponse> searchPosts(String keyword) {

        List<Post> posts =
                postRepository.findByTitleContainingIgnoreCaseOrBodyContainingIgnoreCase(
                        keyword,
                        keyword
                );

        return posts.stream()
                .map(post -> PostResponse.builder()
                        .id(post.getId())
                        .title(post.getTitle())
                        .body(post.getBody())
                        .author(post.getAuthor().getUsername())
                        .voteScore(post.getVoteScore())
                        .commentsCount(post.getCommentCount())
                        .createdAt(post.getCreatedAt())
                        .build())
                .toList();
    }

    private List<UserResponse> searchUsers(String keyword) {
        List<User> users = userRepository.findByUsernameContainingIgnoreCase(keyword);

        return users.stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .displayName(user.getDisplayName())
                        .avatarUrl(user.getAvatarUrl())
                        .build())
                .toList();
    }

    private List<SubredditResponse> searchSubreddits(String keyword) {
        List<Subreddit> subreddits = subredditRepository.findByNameContainingIgnoreCase(keyword);

        return subreddits.stream()
                .map(subreddit -> SubredditResponse.builder()
                        .id(subreddit.getId())
                        .name(subreddit.getName())
                        .description(subreddit.getDescription())
                        .build())
                .toList();
    }
}
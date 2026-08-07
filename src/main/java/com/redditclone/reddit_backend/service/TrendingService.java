package com.redditclone.reddit_backend.service;

import com.redditclone.reddit_backend.dtos.Search.TrendingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TrendingService {

    private final StringRedisTemplate redisTemplate;

    private static final String TRENDING_KEY_PREFIX = "trending:";

    private String getTodayKey() {
        String todayDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        return TRENDING_KEY_PREFIX + todayDate;
    }

    public void increaseSearchCount(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return;
        }

        String key = getTodayKey();
        String cleanKeyword = keyword.trim().toLowerCase();

        Double newScore = redisTemplate.opsForZSet().incrementScore(key, cleanKeyword, 1);


        if (newScore != null && newScore == 1.0) {
            redisTemplate.expire(key, 48, TimeUnit.HOURS);
        }
    }

    public List<TrendingResponse> getTopTrending(int limit) {

        String key = getTodayKey();

        Set<ZSetOperations.TypedTuple<String>> result =
                redisTemplate.opsForZSet()
                        .reverseRangeWithScores(
                                key,
                                0,
                                limit - 1
                        );

        if (result == null || result.isEmpty()) {
            return List.of();
        }

        return result.stream()
                .map(item -> TrendingResponse.builder()
                        .keyword(item.getValue())
                        .searches(item.getScore() != null ? item.getScore().longValue() : 0L)
                        .build())
                .toList();
    }
}
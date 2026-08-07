package com.redditclone.reddit_backend.controller;

import com.redditclone.reddit_backend.dtos.Search.TrendingResponse;
import com.redditclone.reddit_backend.service.TrendingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Trending", description = "Trending endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/trending")
@RequiredArgsConstructor
public class TrendingController {

    private final TrendingService trendingService;



    @Operation(
            summary = "Get top 10 trending search keywords",
            description = "Retrieves a list of top trending search keywords."
    )
    @GetMapping
    public ResponseEntity<List<TrendingResponse>> getTrending() {

        return ResponseEntity.ok(
                trendingService.getTopTrending(10)
        );
    }

}
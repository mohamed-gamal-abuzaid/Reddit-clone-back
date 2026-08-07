package com.redditclone.reddit_backend.controller;

import com.redditclone.reddit_backend.dtos.Search.SearchResponse;
import com.redditclone.reddit_backend.service.SearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Search", description = "Search endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;


    @Operation(
            summary = "Search posts , user , subreddits by keyword",
            description = "Searches for posts , user , subreddits containing the specified keyword."
    )
    @GetMapping
    public ResponseEntity<SearchResponse> search(
            @RequestParam String keyword
    ) {
        return ResponseEntity.ok(searchService.search(keyword));
    }

}
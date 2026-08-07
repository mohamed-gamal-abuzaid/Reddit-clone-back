package com.redditclone.reddit_backend.dtos.Search;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrendingResponse {

    private String keyword;

    private Long searches;

}

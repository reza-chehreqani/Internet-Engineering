package com.articlesharing.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class ArticleSummaryResponse {
    private String id;
    private String title;
    private String abstractText;
    private LocalDateTime publishedAt;
    private int citationCount;
}

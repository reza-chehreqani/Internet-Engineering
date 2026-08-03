package com.articlesharing.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ArticleSummaryResponse {
    private Long id;
    private String title;
    private String abstractText;
    private LocalDateTime publishedAt;
    private Integer citationCount;
    private String authorUsername;
}

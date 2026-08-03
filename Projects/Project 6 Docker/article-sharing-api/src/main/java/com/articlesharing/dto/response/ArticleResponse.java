package com.articlesharing.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class ArticleResponse {
    private Long id;
    private String title;
    private String abstractText;
    private String content;
    private LocalDateTime publishedAt;
    private List<ArticleSummaryResponse> references;
    private String authorUsername;
}

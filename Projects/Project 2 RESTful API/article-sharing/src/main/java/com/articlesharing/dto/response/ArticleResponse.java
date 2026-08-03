package com.articlesharing.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class ArticleResponse {
    private String id;
    private String title;
    private String abstractText;
    private String content;
    private LocalDateTime publishedAt;
    private List<ArticleSummaryResponse> references;
}

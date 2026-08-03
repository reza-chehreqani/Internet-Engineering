package com.articlesharing.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
public class Article {

    @Builder.Default
    private String id = UUID.randomUUID().toString();

    private String title;
    private String abstractText;
    private String content;

    @Builder.Default
    private LocalDateTime publishedAt = LocalDateTime.now();

    private List<String> references;
}

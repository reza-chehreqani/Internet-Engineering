package com.article.application;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Article {
    private String id;
    private String title;
    private String abstractText;
    private String content;
    private List<String> referencedArticles;
    private LocalDateTime publishedAt;

    public Article(String title, String abstractText, String content) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.abstractText = abstractText;
        this.content = content;
        this.referencedArticles = List.of();
        this.publishedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAbstractText() { return abstractText; }
    public String getContent() { return content; }
    public List<String> getReferencedArticles() { return referencedArticles; }
    public LocalDateTime getPublishedAt() { return publishedAt; }

    public void setReferencedArticles(List<String> references) {
        this.referencedArticles = references;
    }
}

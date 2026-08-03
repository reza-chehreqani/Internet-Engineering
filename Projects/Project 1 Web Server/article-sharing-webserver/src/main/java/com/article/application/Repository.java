package com.article.application;

import java.util.*;
import java.util.stream.Collectors;

public class Repository {
    private List<Article> articles = new ArrayList<>();
    private Map<String, Article> articleMap = new HashMap<>();

    public Optional<Article> findById(String id) {
        return Optional.ofNullable(articleMap.get(id));
    }

    public List<Article> findAll() {
        return articles.stream()
                .sorted((a1, a2) ->
                        Integer.compare(countReferences(a2), countReferences(a1)))
                .collect(Collectors.toList());
    }

    public int countReferences(Article article) {
        return (int) articles.stream()
                .filter(a -> a.getReferencedArticles().contains(article.getId()))
                .count();
    }

    public List<Article> search(String query) {
        String q = query.toLowerCase();
        return articles.stream()
                .filter(a -> a.getTitle().toLowerCase().contains(q)
                        || a.getAbstractText().toLowerCase().contains(q))
                .sorted((a1, a2) ->
                        Integer.compare(
                                (a2.getTitle().toLowerCase().contains(q) ? 1 : 0),
                                (a1.getTitle().toLowerCase().contains(q) ? 1 : 0)))
                .collect(Collectors.toList());
    }

    public boolean isTitleUnique(String title) {
        return articles.stream()
                .noneMatch(a -> a.getTitle().equalsIgnoreCase(title));
    }

    public void save(Article article) {
        articleMap.put(article.getId(), article);
        articles.add(article);
    }

    public List<String> findAllIds() {
        return articles.stream().map(Article::getId).toList();
    }
}

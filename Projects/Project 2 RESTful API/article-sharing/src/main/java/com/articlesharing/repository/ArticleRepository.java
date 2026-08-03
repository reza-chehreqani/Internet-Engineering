package com.articlesharing.repository;

import com.articlesharing.model.Article;
import org.springframework.stereotype.Repository;

import java.util.*;

import static java.util.Comparator.reverseOrder;

@Repository
public class ArticleRepository {

    private final List<Article> articles = new ArrayList<>();
    private final Map<String, Article> articleMap = new HashMap<>();

    public List<Article> findAll() {
        return articles.stream()
                .sorted(Comparator
                        .comparing(this::countReferences, reverseOrder())
                        .thenComparing(Article::getPublishedAt, reverseOrder()))
                .toList();
    }

    public int countReferences(Article article) {
        return (int) articles.stream()
                .filter(a -> a.getReferences().contains(article.getId()))
                .count();
    }

    public List<Article> search(String query) {


        if (query == null || query.isBlank())
            return findAll();

        String q = query.toLowerCase();
        return articles.stream()
                .filter(a -> a.getTitle().toLowerCase().contains(q)
                        || a.getAbstractText().toLowerCase().contains(q))
                .sorted(Comparator
                        .comparing((Article a) ->
                                !a.getTitle().toLowerCase().contains(q))
                        .thenComparing(this::countReferences, reverseOrder())
                        .thenComparing(Article::getPublishedAt, reverseOrder()))
                .toList();
    }

    public Optional<Article> findById(String id) {
        return Optional.ofNullable(articleMap.get(id));
    }

    public List<Article> findReferences(Article article) {
        return article.getReferences().stream()
                .map(id -> findById(id).orElse(null))
                .filter(Objects::nonNull)
                .sorted(Comparator
                        .comparing(this::countReferences, reverseOrder())
                        .thenComparing(Article::getPublishedAt, reverseOrder()))
                .toList();
    }

    public boolean isTitleUnique(String title) {
        return articles.stream()
                .noneMatch(a -> a.getTitle().equalsIgnoreCase(title));
    }

    public Article save(Article article) {
        articleMap.put(article.getId(), article);
        articles.add(article);
        return article;
    }

}

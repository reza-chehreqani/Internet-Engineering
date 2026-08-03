package com.article.application;

import java.util.List;
import java.util.Optional;

public class ArticleService {
    private Repository repository;

    public ArticleService() {
        this.repository = new Repository();
    }

    public Article save(String title, String abstractText, String content,
                        List<String> references) throws Exception {
        if (!repository.isTitleUnique(title)) {
            throw new Exception("The article title is not unique!");
        }
        Article article = new Article(title, abstractText, content);
        article.setReferencedArticles(references);
        repository.save(article);
        return article;
    }

    public List<Article> search(String query) {
        return query.isEmpty() ? repository.findAll() : repository.search(query);
    }

    public Optional<Article> findById(String id) {
        return repository.findById(id);
    }

    public List<String> findAllIds() {
        return repository.findAllIds();
    }

    public int countReferences(Article article) {
        return repository.countReferences(article);
    }
}

package com.articlesharing.repository;

import com.articlesharing.model.Article;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArticleRepositoryTest {

    private ArticleRepository repository;

    @BeforeEach
    void setup() {
        repository = new ArticleRepository();
    }

    @Test
    void search_shouldPrioritizeTitleMatches() {

        repository.save(new Article("t","Java Spring","a","c",
                LocalDateTime.now(), List.of()));

        repository.save(new Article("a","t","spring here","c",
                LocalDateTime.now(), List.of()));

        List<Article> result = repository.search("spring");

        assertEquals("t", result.getFirst().getId());
    }

    @Test
    void search_shouldSortByReferenceCount() {

        repository.save(new Article("1","A","a","c",
                LocalDateTime.now(), List.of()));

        repository.save(new Article("2","B","a","c",
                LocalDateTime.now(), List.of()));

        repository.save(new Article("3","C","a","c",
                LocalDateTime.now(), List.of("2")));

        List<Article> result = repository.search(null);

        assertEquals("2", result.getFirst().getId());
    }
}
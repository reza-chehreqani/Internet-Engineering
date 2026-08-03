package com.articlesharing.service;

import com.articlesharing.dto.request.CreateArticleRequest;
import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.exception.DuplicateTitleException;
import com.articlesharing.exception.NotFoundException;
import com.articlesharing.model.Article;
import com.articlesharing.repository.ArticleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    ArticleRepository repository;

    @InjectMocks
    ArticleService service;

    CreateArticleRequest validRequest() {
        CreateArticleRequest request = new CreateArticleRequest();
        request.setTitle("Spring Boot Guide");
        request.setAbstractText("This is a long abstract about spring boot.");
        request.setContent("This is a very long article body content...");
        return request;
    }

    @Test
    void create_NewArticle_shouldSaveArticle_whenValid() {

        when(repository.isTitleUnique(any())).thenReturn(true);
        when(repository.save(any())).thenAnswer(i -> {
            Article article = i.getArgument(0);
            article.setId("i");
            return article;
        });

        ArticleResponse response = service.createNewArticle(validRequest());

        assertEquals("i", response.getId());
        verify(repository).save(any());
    }

    @Test
    void create_NewArticle_shouldThrow_whenDuplicateTitle() {

        when(repository.isTitleUnique(any())).thenReturn(false);

        assertThrows(DuplicateTitleException.class,
                () -> service.createNewArticle(validRequest()));
    }

    @Test
    void find_shouldReturnArticle_whenExists() {
        Article article = new Article("i","t","a","c",
                LocalDateTime.now(), List.of());

        when(repository.findById("i")).thenReturn(Optional.of(article));

        ArticleResponse response = service.get("i");

        assertEquals("t", response.getTitle());
    }

    @Test
    void find_shouldThrow_whenNotFound() {
        when(repository.findById("i")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.get("i"));
    }
}
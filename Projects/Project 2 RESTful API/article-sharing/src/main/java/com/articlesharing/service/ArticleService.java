package com.articlesharing.service;

import com.articlesharing.dto.request.CreateArticleRequest;
import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.exception.BadRequestException;
import com.articlesharing.exception.DuplicateTitleException;
import com.articlesharing.exception.NotFoundException;
import com.articlesharing.model.Article;
import com.articlesharing.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService() { this.repository = new ArticleRepository(); }

    public List<ArticleSummaryResponse> search(String query) {
        return repository.search(query).stream()
                .map(this::toArticleSummaryResponse)
                .toList();
    }

    public ArticleResponse create(CreateArticleRequest request)  {

        if (!repository.isTitleUnique(request.getTitle()))
            throw new DuplicateTitleException("Article title must be unique");

        if (request.getReferenceIds() != null) {
            for(String refId : request.getReferenceIds()){
                repository.findById(refId)
                        .orElseThrow(() -> new BadRequestException("Referenced article not found: " + refId));
            }
        }

        Article article = Article.builder()
                .title(request.getTitle())
                .abstractText(request.getAbstractText())
                .content(request.getContent())
                .references(request.getReferenceIds())
                .build();

        repository.save(article);
        return toArticleResponse(article);
    }

    public ArticleResponse get(String id) {
        Article article = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Article not found with id " + id));
        return toArticleResponse(article);
    }

    private ArticleSummaryResponse toArticleSummaryResponse(Article article) {

        return ArticleSummaryResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .abstractText(article.getAbstractText())
                .publishedAt(article.getPublishedAt())
                .citationCount(repository.countReferences(article))
                .build();
    }

    private ArticleResponse toArticleResponse(Article article) {

        List<ArticleSummaryResponse> references = repository.findReferences(article).stream()
                .map(this::toArticleSummaryResponse)
                .toList();

        return ArticleResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .abstractText(article.getAbstractText())
                .content(article.getContent())
                .publishedAt(article.getPublishedAt())
                .references(references)
                .build();
    }
}

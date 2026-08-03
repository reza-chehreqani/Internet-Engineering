package com.articlesharing.service;

import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.exception.BadRequestException;
import com.articlesharing.exception.DuplicateTitleException;
import com.articlesharing.exception.NotFoundException;
import com.articlesharing.model.Article;
import com.articlesharing.model.User;
import com.articlesharing.repository.ArticleRepository;
import com.articlesharing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    public List<ArticleSummaryResponse> search(String query) {
        List<Article> articles = (query == null || query.isBlank())
                ? articleRepository.findAllSorted()
                : articleRepository.search(query.trim());

        return articles.stream()
                .map(this::toArticleSummaryResponse)
                .toList();
    }

    @Transactional
    public ArticleResponse createNewArticle(Long authorId, String title, String abstractText, String content, Set<Long> referenceIds)  {
        if (articleRepository.existsByTitleIgnoreCase(title))
            throw new DuplicateTitleException("Article title must be unique");

        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Article newArticle = new Article();
        newArticle.setTitle(title);
        newArticle.setAbstractText(abstractText);
        newArticle.setContent(content);
        newArticle.setAuthor(author);

        if (referenceIds != null && !referenceIds.isEmpty()) {
            Set<Article> references = referenceIds.stream()
                    .map(refId -> articleRepository.findById(refId)
                            .orElseThrow(() -> new BadRequestException("Referenced article not found: " + refId)))
                    .collect(Collectors.toSet());
            newArticle.setReferences(references);
        }

        return toArticleResponse(articleRepository.save(newArticle));
    }

    public ArticleResponse get(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Article not found with id " + id));
        return toArticleResponse(article);
    }
    private ArticleSummaryResponse toArticleSummaryResponse(Article article) {
        return new ArticleSummaryResponse(
                article.getId(),
                article.getTitle(),
                article.getAbstractText(),
                article.getPublishedAt(),
                article.getCitationCount(),
                article.getAuthor().getUsername()
        );
    }

    private ArticleResponse toArticleResponse(Article article) {

        List<ArticleSummaryResponse> references = article.getReferences().stream()
                .map(this::toArticleSummaryResponse)
                .toList();

        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getAbstractText(),
                article.getContent(),
                article.getPublishedAt(),
                references,
                article.getAuthor().getUsername()
        );
    }
}

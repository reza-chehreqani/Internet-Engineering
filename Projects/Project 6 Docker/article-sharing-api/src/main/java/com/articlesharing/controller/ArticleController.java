package com.articlesharing.controller;

import com.articlesharing.dto.request.CreateArticleRequest;
import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.security.AuthenticatedUser;
import com.articlesharing.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping
    public List<ArticleSummaryResponse> search(@RequestParam(required = false) String q){
        return articleService.search(q);
    }

    @PostMapping
    public ArticleResponse create(Authentication authentication, @Valid @RequestBody CreateArticleRequest request){
        Long authorId = ((AuthenticatedUser) authentication.getPrincipal()).id();
        return articleService.createNewArticle(
                authorId,
                request.getTitle(),
                request.getAbstractText(),
                request.getContent(),
                request.getReferenceIds()
        );
    }

    @GetMapping("/{id}")
    public ArticleResponse get(@PathVariable Long id){
        return articleService.get(id);
    }
}

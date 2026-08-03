package com.articlesharing.controller;

import com.articlesharing.dto.request.CreateArticleRequest;
import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService service;

    @GetMapping
    public List<ArticleSummaryResponse> search(@RequestParam(required = false) String q){
        return service.search(q);
    }

    @PostMapping
    public ArticleResponse create(@Valid @RequestBody CreateArticleRequest request){
        return service.create(request);
    }

    @GetMapping("/{id}")
    public ArticleResponse get(@PathVariable String id){
        return service.get(id);
    }

}

package com.articlesharing.controller;

import com.articlesharing.dto.request.CreateArticleRequest;
import com.articlesharing.dto.response.ArticleResponse;
import com.articlesharing.dto.response.ArticleSummaryResponse;
import com.articlesharing.service.ArticleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ArticleController.class)
class ArticleControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    ArticleService service;

    ObjectMapper mapper = new ObjectMapper();

    CreateArticleRequest validRequest(){
        CreateArticleRequest request = new CreateArticleRequest();
        request.setTitle("Spring Boot Guide");
        request.setAbstractText("This is a long abstract about spring boot.");
        request.setContent("This is a very long article body content...");
        return request;
    }

    @Test
    void POST_articles_shouldReturn200_whenValid() throws Exception {

        when(service.createNewArticle(any()))
                .thenReturn(
                        ArticleResponse.builder()
                                .id("i")
                                .title("t")
                                .abstractText("a")
                                .content("c")
                                .publishedAt(LocalDateTime.now())
                                .references(List.of())
                                .build());

        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(validRequest())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("i"));
    }

    @Test
    void POST_articles_shouldReturn400_whenInvalid() throws Exception {

        CreateArticleRequest invalid = new CreateArticleRequest();

        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void GET_article_shouldReturn200() throws Exception {

        when(service.get("i"))
                .thenReturn(
                        ArticleResponse.builder()
                                .id("i")
                                .title("t")
                                .abstractText("a")
                                .content("c")
                                .publishedAt(LocalDateTime.now())
                                .references(List.of())
                                .build());

        mockMvc.perform(get("/api/articles/i"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("t"));
    }

    @Test
    void GET_search_shouldReturnList() throws Exception {

        when(service.search("spring"))
                .thenReturn(List.of(
                        ArticleSummaryResponse.builder()
                                .id("i")
                                .title("t")
                                .abstractText("a")
                                .publishedAt(LocalDateTime.now())
                                .referenceCount(0)
                                .build()));

        mockMvc.perform(get("/api/articles?q=spring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("i"));
    }
}
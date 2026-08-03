package com.articlesharing.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class CreateArticleRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Abstract is required")
    private String abstractText;

    @NotBlank(message = "Body is required")
    private String content;

    private List<String> referenceIds = List.of();
}

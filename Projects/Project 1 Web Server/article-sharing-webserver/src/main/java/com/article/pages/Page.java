package com.article.pages;

import com.article.application.ArticleService;
import com.article.webserver.HttpRequest;
import com.article.webserver.HttpResponse;

public interface Page {
    String getPageName();
    HttpResponse handle(HttpRequest request, ArticleService service);
}

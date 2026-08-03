package com.article.pages;

import com.article.application.Article;
import com.article.application.ArticleService;
import com.article.webserver.HttpRequest;
import com.article.webserver.HttpResponse;
import com.article.webserver.HttpStatus;

import java.util.List;
import java.util.Optional;

public class ArticleDetail extends AbstractPage {

    @Override
    public String getPageName() {
        return "Article Detail";
    }

    @Override
    public HttpResponse handle(HttpRequest request, ArticleService service) {
        String fullPath = request.getPath();
        String id = fullPath.substring(this.getClass().getSimpleName().length() + 2);
        Optional<Article> articleOpt = service.findById(id);

        if (articleOpt.isEmpty()) {
            return new HttpResponse(HttpStatus.NOT_FOUND, "Article not found with ID: " + escapeHtml(id));
        }

        Article article = articleOpt.get();
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader(escapeHtml(article.getTitle())));
        html.append("<h1>").append(escapeHtml(article.getTitle())).append("</h1>");


        html.append("<p><strong>Abstract:</strong></p>");
        html.append("<pre>").append(escapeHtml(article.getAbstractText())).append("</pre>");
        html.append("<hr>");
        html.append("<h3>Content:</h3>");
        html.append("<pre>").append(escapeHtml(article.getContent())).append("</pre>");

        html.append("<hr>");
        html.append("<h3>References:</h3>");
        List<String> refIds = article.getReferencedArticles();
        if (refIds.isEmpty()) {
            html.append("<p>No references.</p>");
        } else {
            html.append("<ul>");
            for (String refId : refIds) {
                Optional<Article> ref = service.findById(refId);
                if (ref.isPresent()) {
                    html.append("<li><a href=\"/ArticleDetail/")
                            .append(refId)
                            .append("\">").append(escapeHtml(ref.get().getTitle()))
                            .append("</a></li>");
                }
            }
            html.append("</ul>");
        }

        html.append("<hr>");
        html.append("<p><a href=\"/Articles\">Back to Home</a> | <a href=\"/AddArticle\">Add Article</a></p>");
        html.append(getHtmlFooter());

        HttpResponse response = new HttpResponse(HttpStatus.OK);
        response.setHeader("Content-Type", "text/html; charset=utf-8");
        response.setBody(html.toString());
        return response;
    }
}

package com.article.pages;

import com.article.application.Article;
import com.article.application.ArticleService;
import com.article.webserver.HttpRequest;
import com.article.webserver.HttpResponse;
import com.article.webserver.HttpStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AddArticle extends AbstractPage {

    @Override
    public String getPageName() {
        return "Add Article";
    }


    @Override
    public HttpResponse handle(HttpRequest request, ArticleService service) {
        if (request.getMethod().equals("GET"))
            return handleGET(request, service);
        else if (request.getMethod().equals("POST"))
            return handlePOST(request, service);
        else
            return new HttpResponse(HttpStatus.NOT_FOUND, "Page not found");
    }

    public HttpResponse handleGET(HttpRequest request, ArticleService service) {
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Add Article"));
        html.append("<h1>Add New Article</h1>");
        html.append("<form action=\"/AddArticle\" method=\"post\">");

        html.append("<p><label>Title:</label><br>");
        html.append("<input type=\"text\" name=\"title\" required ");
        html.append("style=\"width: 100%; padding: 8px;\"></p>");

        html.append("<p><label>Abstract:</label><br>");
        html.append("<textarea name=\"abstract\" rows=\"3\" required ");
        html.append("style=\"width: 100%; padding: 8px;\"></textarea></p>");

        html.append("<p><label>Content:</label><br>");
        html.append("<textarea name=\"content\" rows=\"10\" required ");


        html.append("style=\"width: 100%; padding: 8px;\"></textarea></p>");

        html.append("<p><label>References:</label><br>");
        html.append("<select name=\"references\" multiple size=\"6\" ");
        html.append("style=\"width: 100%; padding: 8px;\">");

        for (String id : service.findAllIds()) {
            Optional<Article> opt = service.findById(id);
            if (opt.isPresent()) {
                Article a = opt.get();
                html.append("<option value=\"").append(id)
                        .append("\">").append(escapeHtml(a.getTitle())).append("</option>");
            }
        }

        html.append("</select></p>");
        html.append("<button type=\"submit\">Submit</button>");
        html.append("</form>");
        html.append("<hr><a href=\"/Articles\">Back to Home</a>");
        html.append(getHtmlFooter());

        HttpResponse response = new HttpResponse(HttpStatus.OK);
        response.setHeader("Content-Type", "text/html; charset=utf-8");
        response.setBody(html.toString());
        return response;
    }

    public HttpResponse handlePOST(HttpRequest request, ArticleService service) {
        String title = request.getBodyParameter("title");
        String abstractText = request.getBodyParameter("abstract");
        String content = request.getBodyParameter("content");
        List<String> references = new ArrayList<>();

        String refParam = request.getBodyParameter("references");
        if (refParam != null && !refParam.isEmpty()) {
            String[] refIds = refParam.split(",");
            for (String ref : refIds) {
                if (!ref.isEmpty()) {
                    references.add(ref);
                }
            }
        }

        if (title == null || title.isEmpty()) {
            return new HttpResponse(HttpStatus.BAD_REQUEST, "Title is required");
        }
        if (abstractText == null || abstractText.isEmpty()) {
            return new HttpResponse(HttpStatus.BAD_REQUEST, "Abstract is required");
        }
        if (content == null || content.isEmpty()) {
            return new HttpResponse(HttpStatus.BAD_REQUEST, "Content is required");
        }

        try {
            Article article = service.save(title, abstractText, content, references);

            StringBuilder html = new StringBuilder();
            html.append(getHtmlHeader("Article Added"));
            html.append("<h1>Article Added Successfully!</h1>");
            html.append("<p><strong>Title:</strong> ").append(escapeHtml(title)).append("</p>");
            html.append("<p><a href=\"/ArticleDetail/")
                    .append(article.getId())
                    .append("\">View Article</a></p>");
            html.append("<p><a href=\"/Articles\">Back to Home</a></p>");
            html.append(getHtmlFooter());

            HttpResponse response = new HttpResponse(HttpStatus.OK);
            response.setHeader("Content-Type", "text/html; charset=utf-8");
            response.setBody(html.toString());
            return response;

        } catch (Exception e) {
            StringBuilder html = new StringBuilder();
            html.append(getHtmlHeader("Error"));
            html.append("<h1>Error Adding Article</h1>");
            html.append("<p>").append(escapeHtml(e.getMessage())).append("</p>");
            html.append("<p><a href=\"/AddArticle\">Try Again</a></p>");
            html.append(getHtmlFooter());

            HttpResponse response = new HttpResponse(HttpStatus.BAD_REQUEST);
            response.setHeader("Content-Type", "text/html; charset=utf-8");
            response.setBody(html.toString());
            return response;
        }
    }
}

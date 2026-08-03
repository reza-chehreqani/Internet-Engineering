package com.article.pages;

import com.article.application.Article;
import com.article.application.ArticleService;
import com.article.webserver.HttpRequest;
import com.article.webserver.HttpResponse;
import com.article.webserver.HttpStatus;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class Articles extends AbstractPage {

    @Override
    public String getPageName() {
        return "Articles";
    }

    @Override
    public HttpResponse handle(HttpRequest request, ArticleService service) {
        String query = request.getQueryParameter("query");
        List<Article> articles = service.search(query != null ? query : "");

        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Articles"));
        html.append("<h1>Articles List</h1>");

        // Search form
        html.append("<form action=\"/Articles\" method=\"get\" style=\"margin: 20px 0;\">");
        html.append("<input type=\"text\" name=\"query\" placeholder=\"Search articles...\" ");
        html.append("value=\"" + (query != null ? query : "") + "\" style=\"padding: 8px;\">");
        html.append("<button type=\"submit\" style=\"padding: 8px;\">Search</button>");
        html.append("</form>");

        // Article table
        html.append("<table border=\"1\" cellpadding=\"8\" cellspacing=\"0\" style=\"width: 100%;\">");
        html.append("<tr><th>Title</th><th>Abstract</th><th>Published</th><th>References</th></tr>");

        if (articles.isEmpty()) {
            html.append("<tr><td colspan=\"4\">No articles found.</td></tr>");
        } else {
            DateTimeFormatter pattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for (Article article : articles) {
                int refCount = service.countReferences(article);
                html.append("<tr>");
                html.append("<td><a href=\"/ArticleDetail/")
                        .append(article.getId())
                        .append("\">").append(escapeHtml(article.getTitle()))
                        .append("</a></td>");
                html.append("<td>").append(escapeHtml(article.getAbstractText()))
                        .append("</td>");
                html.append("<td>").append(article.getPublishedAt().format(pattern))
                        .append("</td>");
                html.append("<td>").append(refCount)
                        .append("</td></tr>");
            }
        }

        html.append("</table>");
        html.append("<hr>");
        html.append("<a href=\"/AddArticle\">Add New Article</a>");
        html.append(getHtmlFooter());

        HttpResponse response = new HttpResponse(HttpStatus.OK);
        response.setHeader("Content-Type", "text/html; charset=utf-8");
        response.setBody(html.toString());
        return response;
    }
}
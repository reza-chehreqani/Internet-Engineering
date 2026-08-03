package com.article;

import com.article.webserver.HttpServer;
import com.article.webserver.Router;

public class WebServerApplication {
    private static final int PORT = 8080;
    private HttpServer server;

    public static void main(String[] args) {
        WebServerApplication app = new WebServerApplication();

        app.configureRoutes();

        try {
            app.server.start();

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    private void configureRoutes() {
        Router router = new Router("com.article.pages.");
        server = new HttpServer(PORT, router);
    }
}

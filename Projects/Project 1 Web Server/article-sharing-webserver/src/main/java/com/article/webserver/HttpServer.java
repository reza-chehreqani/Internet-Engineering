package com.article.webserver;

import com.article.application.ArticleService;
import com.article.pages.Page;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class HttpServer {
    private int port;
    private Router router;
    private ServerSocket serverSocket;
    private boolean running = true;

    ArticleService service = new ArticleService();

    public HttpServer(int port, Router router) {
        this.port = port;
        this.router = router;
    }

    public void start() throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Web Server running on http://localhost:8080/Articles");

        while (running) {
            try {
                Socket clientSocket = serverSocket.accept();
                new ClientHandler(clientSocket).start();
            } catch (IOException e) {
                if (running) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void stop() {
        running = false;
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                HttpRequest request = parseRequest(in);
                HttpResponse response = handleRequest(request);

                out.println(response.toProtocolString());
                out.flush();

                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NullPointerException ignored) {}

        }

        private HttpRequest parseRequest(BufferedReader reader) throws IOException {
            HttpRequest request = new HttpRequest();
            String line = reader.readLine();

            String[] parts = line.split(" ");
            request.setMethod(parts[0]);
            request.setPath(parts[1].split("\\?")[0]);

            if (parts[1].contains("?")) {
                String queryString = parts[1].split("\\?")[1];
                if (queryString != null && !queryString.isEmpty()) {
                    for (String param : queryString.split("&")) {
                        String[] kv = param.split("=");
                        if (kv.length == 2) {
                            request.setQueryParameter(kv[0], kv[1]);
                        }
                    }
                }
            }

            while ((line = reader.readLine()) != null && !line.isEmpty()) {
                if (line.contains(":")) {
                    String[] header = line.split(": ");
                    request.getHeaders().put(header[0], header[1]);
                }
            }

            int contentLength = 0;
            if (request.getHeaders().get("Content-Length") != null)
                contentLength = Integer.parseInt(request.getHeaders().get("Content-Length"));

            if (contentLength > 0) {
                char[] bodyBuf = new char[contentLength];
                int readSoFar = 0;

                while (readSoFar < contentLength) {
                    int r = reader.read(bodyBuf, readSoFar, contentLength - readSoFar);
                    if (r == -1) break;
                    readSoFar += r;
                }

                String body = new String(bodyBuf, 0, readSoFar);
                request.setBody(body);

                String contentType = request.getHeaders().get("Content-Type");
                if (contentType != null && contentType.equals("application/x-www-form-urlencoded")) {
                    for (String param : body.split("&")) {
                        String[] kv = param.split("=", 2);
                        if (kv.length == 2) {
                            request.setBodyParameter(kv[0], URLDecoder.decode(kv[1], StandardCharsets.UTF_8));
                        }
                    }
                }
            }

            return request;
        }

        private HttpResponse handleRequest(HttpRequest request) {
            try {
                Page handler = router.getPage(request.getPath());
                return handler.handle(request, service);

            } catch (ClassNotFoundException | InvocationTargetException | NoSuchMethodException |
                     InstantiationException | IllegalAccessException e) {
                return new HttpResponse(HttpStatus.NOT_FOUND, "Page not found");
            }
        }
    }
}

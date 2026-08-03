package com.article.webserver;

import java.util.HashMap;
import java.util.Map;

public class HttpResponse {
    private HttpStatus status;
    private StringBuilder body = new StringBuilder();
    private Map<String, String> headers = new HashMap<>();

    public HttpResponse(HttpStatus status) {
        this.status = status;
    }

    public HttpResponse(HttpStatus status, String message) {
        this.status = status;
        this.headers.put("Content-Type", "text/html; charset=utf-8");
        this.body.append("<html><body><h1>" + status.code() + " " + status.reason() +"</h1><p>" + message + "</p></body></html>");
    }

    public void setHeader(String name, String value) {
        headers.put(name, value);
    }

    public void setBody(String content) {
        this.body.append(content);
    }

    public String getBody() {
        return body.toString();
    }

    public String toProtocolString() {
        StringBuilder protocol = new StringBuilder();
        protocol.append("HTTP/1.1 ").append(status.code())
                .append(" ").append(status.reason()).append("\r\n");

        for (Map.Entry<String, String> header : headers.entrySet()) {
            protocol.append(header.getKey())
                    .append(": ").append(header.getValue())
                    .append("\r\n");
        }

        protocol.append("\r\n");
        protocol.append(getBody());

        return protocol.toString();
    }
}

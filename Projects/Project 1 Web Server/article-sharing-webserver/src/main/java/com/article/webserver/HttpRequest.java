package com.article.webserver;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private String method;
    private String path;
    private String version;
    private Map<String, String> headers = new HashMap<>();
    private String body = "";
    private Map<String, String> bodyParams = new HashMap<>();

    public String getMethod() { return method; }
    public String getPath() { return path; }
    public String getVersion() { return version; }
    public Map<String, String> getHeaders() { return headers; }
    public String getBody() { return body; }

    public void setMethod(String method) { this.method = method; }
    public void setPath(String path) { this.path = path; }
    public void setVersion(String version) { this.version = version; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }
    public void setBody(String body) { this.body = body; }

    public void setQueryParameter(String name, String value) {
        headers.put("query:" + name, value);
    }

    public String getQueryParameter(String name) {
        return headers.get("query:" + name);
    }

    public void setBodyParameter(String key, String value) {
        bodyParams.merge(key, value, (oldVal, newVal) -> oldVal + "," + newVal);
    }

    public String getBodyParameter(String key) {
        return bodyParams.get(key);
    }
}

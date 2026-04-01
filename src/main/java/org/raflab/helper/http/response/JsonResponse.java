package org.raflab.helper.http.response;

import java.nio.charset.StandardCharsets;

public class JsonResponse extends Response {
    private final String json;
    private final int statusCode;

    public JsonResponse(String json) {
        this.json = json;
        this.statusCode = 200;
    }

    public JsonResponse(String json, int statusCode) {
        this.json = json;
        this.statusCode = statusCode;
    }

    @Override
    public String getResponseString() {
        return "HTTP/1.1 " +  statusCode + " OK\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: " + json.getBytes(StandardCharsets.UTF_8).length + "\r\n" +
                "\r\n" +
                json;

    }
}

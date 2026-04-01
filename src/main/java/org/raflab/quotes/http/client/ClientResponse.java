package org.raflab.quotes.http.client;

import java.util.Map;

public class ClientResponse {
    private final int statusCode;
    private final Map<String, String> headers;
    private final String rawBody;

    public ClientResponse(int statusCode, Map<String, String> headers, String rawBody) {
        this.statusCode = statusCode;
        this.headers = headers;
        this.rawBody = rawBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public String getRawBody() {
        return rawBody;
    }
}

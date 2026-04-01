package org.raflab.quotes.http.request;

import org.raflab.quotes.http.HTTPMethod;
import org.raflab.quotes.http.parser.BodyParser;
import org.raflab.quotes.http.parser.QueryParser;

import java.util.Map;

public class Request {
    private final HTTPMethod method;
    private final String path;
    private final String version;
    private final Map<String, String> query;
    private final Map<String, String> headers;
    private final Map<String, String> body;

    public Request(HTTPMethod method, String path, String version, Map<String, String> headers, String rawBody) {
        this.method = method;
        this.path = QueryParser.getCleanPath(path);
        this.version = version;
        this.headers = headers;
        this.query = QueryParser.parseQuery(path);
        this.body = (rawBody != null) ? BodyParser.parse(rawBody, headers.get("content-type")) : null;
    }

    public HTTPMethod getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getVersion() { return version; }

    public Map<String, String> getHeaders() { return headers; }

    public Map<String, String> getQuery() {
        return query;
    }

    public Map<String, String> getBody() {
        return body;
    }
}

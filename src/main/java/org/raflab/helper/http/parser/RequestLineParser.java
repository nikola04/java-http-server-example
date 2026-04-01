package org.raflab.helper.http.parser;

import org.raflab.helper.http.HTTPMethod;

import java.util.StringTokenizer;

public class RequestLineParser {
    public record RequestLine(HTTPMethod method, String path, String version) {}

    public static RequestLine parse(String line) {
        StringTokenizer st = new StringTokenizer(line);
        HTTPMethod method = HTTPMethod.valueOf(st.nextToken());
        String path = st.nextToken();
        String version = st.hasMoreTokens() ? st.nextToken() : "HTTP/1.1";
        return new RequestLine(method, path, version);
    }
}

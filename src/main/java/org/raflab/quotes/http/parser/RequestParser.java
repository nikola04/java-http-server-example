package org.raflab.quotes.http.parser;

import org.raflab.quotes.http.request.Request;

import java.io.BufferedReader;
import java.io.IOException;

public class RequestParser {
    public static Request parse(BufferedReader in) throws IOException {
        String requestLine = in.readLine();
        if (requestLine == null) return null;

        var line = RequestLineParser.parse(requestLine);
        var headers = HeaderParser.parse(in);

        String rawBody = null;
        String contentLength = headers.get("content-length");
        if (contentLength != null) {
            int length = Integer.parseInt(contentLength);
            char[] buf = new char[length];
            int r = in.read(buf, 0, length);
            rawBody = new String(buf);
        }

        return new Request(line.method(), line.path(), line.version(), headers, rawBody);
    }
}

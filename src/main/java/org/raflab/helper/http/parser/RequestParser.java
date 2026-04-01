package org.raflab.helper.http.parser;

import org.raflab.helper.http.request.Request;

import java.io.BufferedReader;
import java.io.IOException;

public class RequestParser {
    public static Request parse(BufferedReader in) throws IOException {
        String requestLine = in.readLine();
        if (requestLine == null) return null;

        var line = RequestLineParser.parse(requestLine);

        return new Request(line.method(), line.path(), line.version());
    }
}

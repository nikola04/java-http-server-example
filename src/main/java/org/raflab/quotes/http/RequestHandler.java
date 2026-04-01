package org.raflab.quotes.http;

import org.raflab.quotes.http.request.Request;
import org.raflab.quotes.http.response.Response;

import java.io.IOException;

public interface RequestHandler {
    Response handleRequest(Request request) throws IOException;
}

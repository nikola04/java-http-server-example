package org.raflab.helper.http;

import org.raflab.helper.http.request.Request;
import org.raflab.helper.http.response.Response;

import java.io.IOException;

public interface RequestHandler {
    Response handleRequest(Request request) throws IOException;
}

package org.raflab.quotes.app;

import org.raflab.quotes.http.HTTPMethod;
import org.raflab.quotes.http.request.Request;
import org.raflab.quotes.http.response.Response;

public interface Controller {
    Response handle(Request request, HTTPMethod method);
}

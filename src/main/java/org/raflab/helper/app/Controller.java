package org.raflab.helper.app;

import org.raflab.helper.http.HTTPMethod;
import org.raflab.helper.http.request.Request;
import org.raflab.helper.http.response.Response;

public interface Controller {
    Response handle(Request request, HTTPMethod method);
}

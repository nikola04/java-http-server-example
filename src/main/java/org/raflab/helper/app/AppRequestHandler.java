package org.raflab.helper.app;

import org.raflab.helper.http.HTTPMethod;
import org.raflab.helper.http.RequestHandler;
import org.raflab.helper.http.request.Request;
import org.raflab.helper.http.response.Response;
import org.raflab.helper.http.response.StatusResponse;

public class AppRequestHandler implements RequestHandler {
    @Override
    public Response handleRequest(Request request) {
        Response response;
        if (request.getPath().equals("/quote") && request.getMethod().equals(HTTPMethod.GET)) {
            Controller controller = new QuoteController();
            response = controller.handle(request, HTTPMethod.GET);
        } else response = new StatusResponse(404);

        return response;
    }
}

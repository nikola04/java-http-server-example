package org.raflab.quotes.app;

import org.raflab.quotes.http.HTTPMethod;
import org.raflab.quotes.http.RequestHandler;
import org.raflab.quotes.http.request.Request;
import org.raflab.quotes.http.response.NotImplementedResponse;
import org.raflab.quotes.http.response.Response;
import org.raflab.quotes.http.response.StatusResponse;

public class AppRequestHandler implements RequestHandler {
    @Override
    public Response handleRequest(Request request) {
        Response response;
        if (request.getPath().equals("/quotes") && request.getMethod().equals(HTTPMethod.GET)) {
            Controller controller = new QuotesController();
            response = controller.handle(request, HTTPMethod.GET);
        }
        else if (request.getPath().equals("/save-quote") && request.getMethod().equals(HTTPMethod.POST)) {
            Controller controller = new QuotesController();
            response = controller.handle(request, HTTPMethod.POST);
        } else
            response = new StatusResponse(404, "Not Found");

        if (response == null)
            return new NotImplementedResponse();
        return response;
    }
}

package org.raflab.helper.app;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.raflab.helper.app.models.Quote;
import org.raflab.helper.http.HTTPMethod;
import org.raflab.helper.http.request.Request;
import org.raflab.helper.http.response.JsonResponse;
import org.raflab.helper.http.response.Response;
import org.raflab.helper.http.response.StatusResponse;

import java.util.List;
import java.util.Random;

public class QuoteController implements Controller {
    @Override
    public Response handle(Request request, HTTPMethod method) {
        if (method == HTTPMethod.GET) {
            return doGet();
        }
        return null;
    }

    private Response doGet() {
        List<Quote> quotes = Database.getInstance().getQuotes();

        Random rand = new Random();
        int randomIndex = rand.nextInt(quotes.size());
        Quote randomQuote = quotes.get(randomIndex);

        try {
            String json = new ObjectMapper().writeValueAsString(randomQuote);
            return new JsonResponse(json);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return new StatusResponse(500, e.getMessage());
        }
    }
}

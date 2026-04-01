package org.raflab.quotes.app;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.raflab.quotes.app.models.Quote;
import org.raflab.quotes.http.HTTPMethod;
import org.raflab.quotes.http.client.ClientResponse;
import org.raflab.quotes.http.client.HttpClient;
import org.raflab.quotes.http.request.Request;
import org.raflab.quotes.http.response.HtmlResponse;
import org.raflab.quotes.http.response.RedirectResponse;
import org.raflab.quotes.http.response.Response;
import org.raflab.quotes.http.response.StatusResponse;
import org.raflab.quotes.templates.TemplatesCore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class QuotesController implements Controller {
    @Override
    public Response handle(Request request, HTTPMethod method) {
        if (method == HTTPMethod.GET)
            return this.doGet();
        if (method == HTTPMethod.POST)
            return this.doPost(request.getBody());
        return null;
    }
    private Response doGet() {
        List<Quote> quotes = Database.getInstance().getQuotes();
        Quote quote = this.fetchQuoteOfTheDay();

        if (quote == null) {
            return new StatusResponse(500);
        }

        String quotesHtml = quotes.stream()
                .map(Quote::toHTML)
                .collect(Collectors.joining());

        Map<String, String> vars = new HashMap<>();
        vars.put("quotes", quotesHtml);
        vars.put("quoteOfTheDay", quote.toHTML());
        String html = TemplatesCore.renderHTML("quotes.html", vars);

        return new HtmlResponse(html);
    }

    private Quote fetchQuoteOfTheDay() {
        try {
            HttpClient client = new HttpClient("localhost", 8081);
            ClientResponse response = client.get("/quote");

            Map<String, String> json = new ObjectMapper().readValue(
                    response.getRawBody(),
                    new TypeReference<Map<String, String>>() {}
            );

            return new Quote(json.get("author"), json.get("quote"));
        } catch (Exception e) {
            return null;
        }
    }

    private Response doPost(Map<String, String> body) {
        if (body == null || !body.containsKey("author") || !body.containsKey("quote"))
            return new StatusResponse(400, "Bad Request");

        String author = body.get("author");
        String quote = body.get("quote");

        if (!author.isBlank() && !quote.isBlank()) {
            Quote quoteObject = new Quote(author, quote);
            Database.getInstance().getQuotes().add(quoteObject);
        }

        return new RedirectResponse("/quotes");
    }
}

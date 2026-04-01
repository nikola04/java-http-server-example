package org.raflab.quotes.http.response;

import java.nio.charset.StandardCharsets;

public class HtmlResponse extends Response {

    private final String html;

    public HtmlResponse(String html) {
        this.html = html;
    }

    @Override
    public String getResponseString() {
        int length = html.getBytes(StandardCharsets.UTF_8).length;
        String response = "HTTP/1.1 200 OK \r\n" +
                "Content-Type: text/html" + "\r\n" +
                "Content-Length: " + length + "\r\n\r\n";
        response += html;

        return response;
    }
}

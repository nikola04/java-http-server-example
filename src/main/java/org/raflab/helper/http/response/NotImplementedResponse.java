package org.raflab.helper.http.response;

public class NotImplementedResponse extends Response {
    @Override
    public String getResponseString() {
        return "HTTP/1.1 501 Not Implemented\r\n\r\n";
    }
}

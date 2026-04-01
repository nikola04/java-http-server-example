package org.raflab.quotes.http.response;

public class StatusResponse extends Response {
    private final int statusCode;
    private final String statusString;

    public StatusResponse(int statusCode) {
        this.statusCode = statusCode;
        this.statusString = "";
    }
    public StatusResponse(int statusCode, String statusString) {
        this.statusCode = statusCode;
        this.statusString = statusString;
    }

    @Override
    public String getResponseString() {
        return "HTTP/1.1 " + this.statusCode + " " + this.statusString + " \r\n\r\n";
    }
}

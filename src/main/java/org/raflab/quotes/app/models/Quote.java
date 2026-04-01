package org.raflab.quotes.app.models;

public class Quote {
    private final String author;
    private final String quote;
    public Quote(String author, String quote) {
        this.author = author;
        this.quote = quote;
    }

    public String getAuthor() {
        return author;
    }

    public String getQuote() {
        return quote;
    }

    @Override
    public String toString() {
        return this.author + ": " + this.quote;
    }

    public String toHTML() {
        return "<div class=\"quote\"><p>" + this.toString() + "</p></div>";
    }
}

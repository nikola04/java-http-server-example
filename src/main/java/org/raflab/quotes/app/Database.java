package org.raflab.quotes.app;

import org.raflab.quotes.app.models.Quote;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Database {
    private static Database instance;

    private final List<Quote> quotes = new CopyOnWriteArrayList<>();

    public static Database getInstance() {
        if (instance == null) instance = new Database();
        return instance;
    }

    public List<Quote> getQuotes() {
        return quotes;
    }
}

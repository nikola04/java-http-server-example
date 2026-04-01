package org.raflab.helper.app;

import org.raflab.helper.app.models.Quote;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Database {
    private static Database instance;

    private final List<Quote> quotes;

    private Database() {
        this.quotes = new ArrayList<>();
        this.quotes.add(new Quote("Oscar Wilde", "Be yourself; everyone else is already taken."));
        this.quotes.add(new Quote("Marilyn Monroe", "I'm selfish, impatient and a little insecure. I make mistakes, I am out of control and at times hard to handle. But if you can't handle me at my worst, then you sure as hell don't deserve me at my best."));
        this.quotes.add(new Quote("Frank Zappa", "So many books, so little time."));
        this.quotes.add(new Quote("Albert Einstein", "Two things are infinite: the universe and human stupidity; and I'm not sure about the universe."));
        this.quotes.add(new Quote("Marcus Tullius Cicero", "A room without books is like a body without a soul."));
    }

    public static Database getInstance() {
        if (instance == null) instance = new Database();
        return instance;
    }

    public List<Quote> getQuotes() {
        return quotes;
    }
}

package org.raflab.quotes.http.server;

import org.raflab.quotes.app.AppRequestHandler;
import org.raflab.quotes.http.RequestHandler;
import org.raflab.quotes.http.parser.RequestParser;
import org.raflab.quotes.http.request.Request;
import org.raflab.quotes.http.response.Response;

import java.io.*;
import java.net.Socket;

public class ServerThread implements Runnable {
    private final Socket socket;
    private final RequestHandler requestHandler;

    private final BufferedReader in;
    private final PrintWriter out;
    public ServerThread(Socket socket){
        this.socket = socket;
        this.requestHandler = new AppRequestHandler();

        try{
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void handleSocket() throws IOException {
        Request request = RequestParser.parse(in);
        if (request == null) return;

        Response response = requestHandler.handleRequest(request);
        if (response == null) return;

        out.print(response.getResponseString());
    }

    @Override
    public void run() {
        try {
            try {
                this.handleSocket();
            } catch (Exception e) {
                e.printStackTrace();
            }

            out.close();
            in.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

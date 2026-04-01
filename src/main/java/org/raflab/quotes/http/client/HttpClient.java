package org.raflab.quotes.http.client;

import org.raflab.quotes.http.parser.BodyParser;
import org.raflab.quotes.http.parser.HeaderParser;

import java.io.*;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class HttpClient {
    private final String host;
    private final int port;

    public HttpClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public ClientResponse get(String path) throws IOException {
        try (Socket socket = new Socket(host, port)) {
            PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.print("GET " + path + " HTTP/1.1\r\n");
            out.print("Connection: close\r\n");
            out.print("\r\n");
            out.flush();

            return parseResponse(in);
        }
    }

    private ClientResponse parseResponse(BufferedReader in) throws IOException {
        String statusLine = in.readLine();
        int statusCode = Integer.parseInt(statusLine.split(" ")[1]);

        Map<String, String> headers = HeaderParser.parse(in);

        String body = null;
        String contentLength = headers.get("content-length");
        if (contentLength != null) {
            char[] buf = new char[Integer.parseInt(contentLength)];
            int r = in.read(buf, 0, buf.length);
            body = new String(buf);
        }

        return new ClientResponse(statusCode, headers, body);
    }
}

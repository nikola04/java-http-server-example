package org.raflab.quotes.http.parser;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class BodyParser {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static Map<String, String> parse(String rawBody, String contentType) {
        if (rawBody == null || rawBody.isEmpty()) return null;

        if (contentType != null && contentType.contains("application/json")) {
            return parseJson(rawBody);
        } else if (contentType != null && contentType.contains("application/x-www-form-urlencoded")) {
            return parseFormEncoded(rawBody);
        }
        return null;
    }

    private static Map<String, String> parseJson(String rawBody) {
        try {
            return mapper.readValue(rawBody, new TypeReference<Map<String, String>>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Invalid JSON body", e);
        }
    }

    private static Map<String, String> parseFormEncoded(String rawBody) {
        Map<String, String> map = new HashMap<>();
        StringTokenizer st = new StringTokenizer(rawBody, "&");
        while (st.hasMoreTokens()) {
            String kvPair = st.nextToken();
            if (!kvPair.contains("=")) continue;
            String[] parts = kvPair.split("=", 2);
            map.put(
                    URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                    URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
            );
        }
        return map;
    }
}

package org.raflab.quotes.http.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class QueryParser {
    public static Map<String, String> parseQuery(String path) {
        String query = getQuery(path);

        if (query == null) return null;
        Map<String, String> map = new HashMap<String, String>();

        StringTokenizer st = new StringTokenizer(query, "&");
        while (st.hasMoreTokens()) {
            String kvPair = st.nextToken();
            if (!kvPair.contains("=")) continue;
            String[] parts  = kvPair.split("=");
            map.put(parts[0], parts[1]);
        }

        return map;
    }

    public static String getCleanPath(String path) {
        StringTokenizer st = new StringTokenizer(path, "?");
        if (st.countTokens() < 1) return path;
        return st.nextToken();
    }

    private static String getQuery(String path) {
        StringTokenizer st = new StringTokenizer(path, "?");
        if (st.countTokens() < 2) return null;
        st.nextToken();
        return st.nextToken();
    }
}

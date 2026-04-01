package org.raflab.quotes.templates;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class TemplatesCore {
    public static String renderHTML(String file, Map<String, String> vars) throws RuntimeException {
        String template = loadTemplate(file);

        for (Map.Entry<String, String> entry : vars.entrySet()) {
            template = template.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }

        return template;
    }

    private static String loadTemplate(String file) {
        try (InputStream in = TemplatesCore.class.getClassLoader().getResourceAsStream(file)) {
            if (in == null) throw new RuntimeException("Unable to load HTML file " + file);
            return new String(in.readAllBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

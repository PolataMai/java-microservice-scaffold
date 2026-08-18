package io.github.polatamai.scaffold.core.generator;

import io.github.polatamai.scaffold.core.ScaffoldException;

import java.util.Map;
import java.util.regex.Pattern;

final class TemplateRenderer {

    private static final Pattern UNRESOLVED_TOKEN = Pattern.compile("\\{\\{[A-Za-z][A-Za-z0-9]*}}");

    private TemplateRenderer() {
    }

    static String render(String template, Map<String, String> values) {
        String rendered = template;
        for (var entry : values.entrySet()) {
            rendered = rendered.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        var matcher = UNRESOLVED_TOKEN.matcher(rendered);
        if (matcher.find()) {
            throw new ScaffoldException("Unresolved template token: " + matcher.group());
        }
        return rendered;
    }
}

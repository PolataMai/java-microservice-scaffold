package io.github.polatamai.scaffold.core.feature;

import io.github.polatamai.scaffold.core.ScaffoldException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class ClasspathTemplates {

    private ClasspathTemplates() {
    }

    public static List<TemplateAsset> loadManifest(Class<?> anchor, String manifestResource) {
        try (InputStream input = requireResource(anchor, manifestResource);
             var reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            List<TemplateAsset> assets = new ArrayList<>();
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] fields = trimmed.split("\\|", -1);
                if (fields.length != 4) {
                    throw new ScaffoldException("Invalid template manifest entry at " + manifestResource + ":" + lineNumber);
                }
                String target = fields[0].trim();
                String source = fields[1].trim();
                boolean rendered = Boolean.parseBoolean(fields[2].trim());
                boolean executable = Boolean.parseBoolean(fields[3].trim());
                assets.add(new TemplateAsset(target, readUtf8(anchor, source), rendered, executable));
            }
            return List.copyOf(assets);
        } catch (IOException exception) {
            throw new ScaffoldException("Cannot load template manifest: " + manifestResource, exception);
        }
    }

    private static String readUtf8(Class<?> anchor, String resource) throws IOException {
        try (InputStream input = requireResource(anchor, resource)) {
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static InputStream requireResource(Class<?> anchor, String resource) {
        InputStream input = anchor.getResourceAsStream(resource);
        if (input == null) {
            throw new ScaffoldException("Missing classpath template resource: " + resource);
        }
        return input;
    }
}

package io.github.polatamai.scaffold.core.generator;

import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.model.ProjectSpec;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class TemplateContext {

    private TemplateContext() {
    }

    static Map<String, String> create(ProjectSpec spec, List<ScaffoldFeature> features) {
        var values = new LinkedHashMap<String, String>();
        values.put("projectName", spec.projectName());
        values.put("artifactId", spec.artifactId());
        values.put("groupId", spec.groupId());
        values.put("packageName", spec.packageName());
        values.put("packagePath", spec.packageName().replace('.', '/'));
        values.put("applicationClassName", applicationClassName(spec.artifactId()));
        values.put("description", spec.description());
        values.put("descriptionXml", escapeXml(spec.description()));
        values.put("selectedFeatures", spec.features().isEmpty() ? "none" : String.join(", ", spec.features()));
        values.put("featureDependencies", featureDependencies(features));
        return Map.copyOf(values);
    }

    private static String featureDependencies(List<ScaffoldFeature> features) {
        return features.stream()
                .flatMap(feature -> feature.mavenDependencies().stream())
                .map(dependency -> indent(dependency.strip(), 8))
                .reduce((left, right) -> left + System.lineSeparator() + right)
                .orElse("        <!-- No optional infrastructure dependencies selected. -->");
    }

    private static String indent(String text, int spaces) {
        String prefix = " ".repeat(spaces);
        return prefix + text.replace(System.lineSeparator(), System.lineSeparator() + prefix);
    }

    private static String applicationClassName(String artifactId) {
        StringBuilder name = new StringBuilder();
        for (String part : artifactId.split("-")) {
            if (!part.isEmpty()) {
                name.append(part.substring(0, 1).toUpperCase(Locale.ROOT)).append(part.substring(1));
            }
        }
        return name.append("Application").toString();
    }

    private static String escapeXml(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}

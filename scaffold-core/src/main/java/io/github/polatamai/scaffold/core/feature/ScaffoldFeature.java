package io.github.polatamai.scaffold.core.feature;

import java.util.List;

public interface ScaffoldFeature {

    String id();

    String displayName();

    default int order() {
        return 100;
    }

    default boolean required() {
        return false;
    }

    List<TemplateAsset> assets();

    default List<String> mavenDependencies() {
        return List.of();
    }
}

package io.github.polatamai.scaffold.core.feature;

import java.util.Objects;

public record TemplateAsset(String targetPath, String content, boolean rendered, boolean executable) {

    public TemplateAsset {
        Objects.requireNonNull(targetPath, "targetPath");
        Objects.requireNonNull(content, "content");
    }
}

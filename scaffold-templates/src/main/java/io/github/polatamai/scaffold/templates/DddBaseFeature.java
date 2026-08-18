package io.github.polatamai.scaffold.templates;

import io.github.polatamai.scaffold.core.feature.ClasspathTemplates;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;

import java.util.List;

public final class DddBaseFeature implements ScaffoldFeature {

    @Override
    public String id() {
        return "base";
    }

    @Override
    public String displayName() {
        return "DDD + observability baseline";
    }

    @Override
    public int order() {
        return 0;
    }

    @Override
    public boolean required() {
        return true;
    }

    @Override
    public List<TemplateAsset> assets() {
        return ClasspathTemplates.loadManifest(DddBaseFeature.class, "/scaffold/base/manifest.txt");
    }
}

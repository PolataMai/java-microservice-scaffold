package io.github.polatamai.scaffold.modules.dubbo;

import io.github.polatamai.scaffold.core.feature.ClasspathTemplates;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;

import java.util.List;

public final class DubboFeature implements ScaffoldFeature {

    @Override
    public String id() {
        return "dubbo";
    }

    @Override
    public String displayName() {
        return "Dubbo notification gateway adapter";
    }

    @Override
    public int order() {
        return 40;
    }

    @Override
    public List<TemplateAsset> assets() {
        return ClasspathTemplates.loadManifest(DubboFeature.class, "/scaffold/dubbo/manifest.txt");
    }

    @Override
    public List<String> mavenDependencies() {
        return List.of("""
                <dependency>
                    <groupId>org.apache.dubbo</groupId>
                    <artifactId>dubbo</artifactId>
                    <version>3.3.6</version>
                </dependency>""");
    }
}

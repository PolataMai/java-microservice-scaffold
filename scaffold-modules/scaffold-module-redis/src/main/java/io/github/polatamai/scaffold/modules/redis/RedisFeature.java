package io.github.polatamai.scaffold.modules.redis;

import io.github.polatamai.scaffold.core.feature.ClasspathTemplates;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;

import java.util.List;

public final class RedisFeature implements ScaffoldFeature {

    @Override
    public String id() {
        return "redis";
    }

    @Override
    public String displayName() {
        return "Redis cache adapter";
    }

    @Override
    public int order() {
        return 30;
    }

    @Override
    public List<TemplateAsset> assets() {
        return ClasspathTemplates.loadManifest(RedisFeature.class, "/scaffold/redis/manifest.txt");
    }

    @Override
    public List<String> mavenDependencies() {
        return List.of("""
                <dependency>
                    <groupId>io.lettuce</groupId>
                    <artifactId>lettuce-core</artifactId>
                </dependency>""");
    }
}

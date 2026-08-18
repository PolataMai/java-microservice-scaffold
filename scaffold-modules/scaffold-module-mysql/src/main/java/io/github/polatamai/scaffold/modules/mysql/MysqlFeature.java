package io.github.polatamai.scaffold.modules.mysql;

import io.github.polatamai.scaffold.core.feature.ClasspathTemplates;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;

import java.util.List;

public final class MysqlFeature implements ScaffoldFeature {

    @Override
    public String id() {
        return "mysql";
    }

    @Override
    public String displayName() {
        return "MySQL repository adapter";
    }

    @Override
    public int order() {
        return 20;
    }

    @Override
    public List<TemplateAsset> assets() {
        return ClasspathTemplates.loadManifest(MysqlFeature.class, "/scaffold/mysql/manifest.txt");
    }

    @Override
    public List<String> mavenDependencies() {
        return List.of("""
                <dependency>
                    <groupId>com.mysql</groupId>
                    <artifactId>mysql-connector-j</artifactId>
                    <scope>runtime</scope>
                </dependency>""");
    }
}

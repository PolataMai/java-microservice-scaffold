package io.github.polatamai.scaffold.tests;

import io.github.polatamai.scaffold.core.feature.FeatureRegistry;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.generator.ScaffoldGenerator;
import io.github.polatamai.scaffold.core.model.ProjectSpec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class GeneratedProjectTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void discoversTheBaseAndThreeOptionalFeatures() {
        FeatureRegistry registry = FeatureRegistry.discover();

        assertThat(registry.all()).extracting(ScaffoldFeature::id)
                .containsExactly("base", "mysql", "redis", "dubbo");
    }

    @Test
    void generatesOnlySelectedInfrastructure() throws Exception {
        var spec = new ProjectSpec(
                "orders-service",
                "com.example",
                "orders-service",
                "com.example.orders",
                "Orders sample",
                Set.of("redis")
        );

        Path project = new ScaffoldGenerator(FeatureRegistry.discover())
                .generate(spec, temporaryDirectory)
                .path();

        String pom = Files.readString(project.resolve("pom.xml"));
        assertThat(pom).contains("lettuce-core").doesNotContain("mysql-connector-j").doesNotContain("org.apache.dubbo");
        assertThat(project.resolve("src/main/resources/application-redis.yml")).exists();
        assertThat(project.resolve("src/main/resources/application-mysql.yml")).doesNotExist();
        assertThat(Files.readString(project.resolve("src/main/resources/application-local.yml")))
                .contains("mode: memory");
    }
}

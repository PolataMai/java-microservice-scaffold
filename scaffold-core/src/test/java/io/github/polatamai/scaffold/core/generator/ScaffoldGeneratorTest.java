package io.github.polatamai.scaffold.core.generator;

import io.github.polatamai.scaffold.core.ScaffoldException;
import io.github.polatamai.scaffold.core.feature.FeatureRegistry;
import io.github.polatamai.scaffold.core.feature.ScaffoldFeature;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;
import io.github.polatamai.scaffold.core.model.ProjectSpec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScaffoldGeneratorTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void rendersAProjectAndDoesNotOverwriteIt() throws Exception {
        ScaffoldFeature base = feature("base", true,
                new TemplateAsset("README.md", "# {{projectName}}", true, false));
        var generator = new ScaffoldGenerator(new FeatureRegistry(List.of(base)));
        ProjectSpec spec = ProjectSpec.defaults("sample-service", "com.example", Set.of());

        GeneratedProject generated = generator.generate(spec, temporaryDirectory);

        assertThat(Files.readString(generated.path().resolve("README.md"))).isEqualTo("# sample-service");
        assertThatThrownBy(() -> generator.generate(spec, temporaryDirectory))
                .isInstanceOf(ScaffoldException.class)
                .hasMessageContaining("not empty");
    }

    @Test
    void rejectsAFeatureThatEscapesTheTargetDirectory() {
        ScaffoldFeature base = feature("base", true,
                new TemplateAsset("../outside.txt", "unsafe", false, false));
        var generator = new ScaffoldGenerator(new FeatureRegistry(List.of(base)));

        assertThatThrownBy(() -> generator.generate(
                ProjectSpec.defaults("sample-service", "com.example", Set.of()), temporaryDirectory))
                .isInstanceOf(ScaffoldException.class)
                .hasMessageContaining("Unsafe template target path");
    }

    private static ScaffoldFeature feature(String id, boolean required, TemplateAsset asset) {
        return new ScaffoldFeature() {
            @Override
            public String id() {
                return id;
            }

            @Override
            public String displayName() {
                return id;
            }

            @Override
            public boolean required() {
                return required;
            }

            @Override
            public List<TemplateAsset> assets() {
                return List.of(asset);
            }
        };
    }
}

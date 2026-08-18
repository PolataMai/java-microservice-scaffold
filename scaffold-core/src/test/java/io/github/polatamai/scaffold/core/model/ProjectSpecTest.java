package io.github.polatamai.scaffold.core.model;

import io.github.polatamai.scaffold.core.ScaffoldException;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProjectSpecTest {

    @Test
    void createsSafeDefaults() {
        ProjectSpec spec = ProjectSpec.defaults("payment-service", "com.example", Set.of("redis", "mysql"));

        assertThat(spec.artifactId()).isEqualTo("payment-service");
        assertThat(spec.packageName()).isEqualTo("com.example.paymentservice");
        assertThat(spec.features()).containsExactly("mysql", "redis");
    }

    @Test
    void rejectsPathLikeArtifactId() {
        assertThatThrownBy(() -> new ProjectSpec(
                "payment-service", "com.example", "../payment", "com.example.payment", "sample", Set.of()))
                .isInstanceOf(ScaffoldException.class)
                .hasMessageContaining("Artifact id");
    }
}

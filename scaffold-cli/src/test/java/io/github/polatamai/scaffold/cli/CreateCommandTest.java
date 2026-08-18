package io.github.polatamai.scaffold.cli;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class CreateCommandTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void createsAProjectWithoutInvokingMaven() {
        int exitCode = new CommandLine(new JmsCli()).execute(
                "create",
                "sample-service",
                "--features", "mysql,redis,dubbo",
                "--output", temporaryDirectory.toString(),
                "--skip-verify"
        );

        Path project = temporaryDirectory.resolve("sample-service");
        assertThat(exitCode).isZero();
        assertThat(project.resolve("mvnw")).isExecutable();
        assertThat(project.resolve("src/main/resources/application-mysql.yml")).exists();
        assertThat(Files.exists(project.resolve("src/main/resources/application-redis.yml"))).isTrue();
        assertThat(Files.exists(project.resolve("src/main/resources/application-dubbo.yml"))).isTrue();
    }
}

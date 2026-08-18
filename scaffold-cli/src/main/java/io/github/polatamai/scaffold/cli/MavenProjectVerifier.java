package io.github.polatamai.scaffold.cli;

import io.github.polatamai.scaffold.core.ScaffoldException;

import java.io.IOException;
import java.nio.file.Path;

final class MavenProjectVerifier {

    private MavenProjectVerifier() {
    }

    static int verify(Path projectDirectory) {
        boolean windows = System.getProperty("os.name").toLowerCase().contains("win");
        String wrapper = windows ? "mvnw.cmd" : "./mvnw";
        ProcessBuilder processBuilder = new ProcessBuilder(wrapper, "--batch-mode", "verify")
                .directory(projectDirectory.toFile())
                .inheritIO();
        try {
            return processBuilder.start().waitFor();
        } catch (IOException exception) {
            throw new ScaffoldException("Cannot start generated Maven wrapper", exception);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new ScaffoldException("Generated Maven verification was interrupted", exception);
        }
    }
}

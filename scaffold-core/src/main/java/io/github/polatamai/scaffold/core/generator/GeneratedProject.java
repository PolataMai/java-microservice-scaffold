package io.github.polatamai.scaffold.core.generator;

import java.nio.file.Path;
import java.util.List;

public record GeneratedProject(Path path, List<String> features, int fileCount) {
}

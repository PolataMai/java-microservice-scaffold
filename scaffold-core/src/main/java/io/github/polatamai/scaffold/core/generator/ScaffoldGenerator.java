package io.github.polatamai.scaffold.core.generator;

import io.github.polatamai.scaffold.core.ScaffoldException;
import io.github.polatamai.scaffold.core.feature.FeatureRegistry;
import io.github.polatamai.scaffold.core.feature.TemplateAsset;
import io.github.polatamai.scaffold.core.model.ProjectSpec;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class ScaffoldGenerator {

    private final FeatureRegistry registry;

    public ScaffoldGenerator(FeatureRegistry registry) {
        this.registry = registry;
    }

    public GeneratedProject generate(ProjectSpec spec, Path outputDirectory) {
        Path parent = outputDirectory.toAbsolutePath().normalize();
        Path target = parent.resolve(spec.artifactId()).normalize();
        if (!target.getParent().equals(parent)) {
            throw new ScaffoldException("Generated project must be a direct child of the output directory.");
        }

        var selected = registry.select(spec.features());
        Map<String, String> context = TemplateContext.create(spec, selected);
        Path temporary = null;
        try {
            Files.createDirectories(parent);
            ensureTargetAvailable(target);
            temporary = Files.createTempDirectory(parent, "." + spec.artifactId() + ".scaffold-");
            int fileCount = writeAssets(temporary, selected.stream().flatMap(feature -> feature.assets().stream()).toList(), context);
            if (Files.exists(target)) {
                Files.delete(target);
            }
            moveIntoPlace(temporary, target);
            temporary = null;
            return new GeneratedProject(
                    target,
                    selected.stream().map(feature -> feature.id()).toList(),
                    fileCount
            );
        } catch (IOException exception) {
            throw new ScaffoldException("Cannot generate project at " + target + ": " + exception.getMessage(), exception);
        } finally {
            deleteTemporaryTree(temporary);
        }
    }

    private static int writeAssets(Path root, Iterable<TemplateAsset> assets, Map<String, String> context) throws IOException {
        Set<Path> targets = new HashSet<>();
        int count = 0;
        for (TemplateAsset asset : assets) {
            String targetPath = TemplateRenderer.render(asset.targetPath(), context);
            Path relative = Path.of(targetPath).normalize();
            if (relative.isAbsolute() || relative.startsWith("..") || relative.toString().isBlank()) {
                throw new ScaffoldException("Unsafe template target path: " + targetPath);
            }
            Path target = root.resolve(relative).normalize();
            if (!target.startsWith(root)) {
                throw new ScaffoldException("Template target escaped the generated project: " + targetPath);
            }
            if (!targets.add(relative)) {
                throw new ScaffoldException("Multiple features generate the same path: " + relative);
            }
            Files.createDirectories(target.getParent());
            String content = asset.rendered() ? TemplateRenderer.render(asset.content(), context) : asset.content();
            Files.writeString(target, content, StandardCharsets.UTF_8);
            if (asset.executable()) {
                makeExecutable(target);
            }
            count++;
        }
        return count;
    }

    private static void ensureTargetAvailable(Path target) throws IOException {
        if (!Files.exists(target)) {
            return;
        }
        if (!Files.isDirectory(target)) {
            throw new ScaffoldException("Target already exists and is not a directory: " + target);
        }
        try (var entries = Files.list(target)) {
            if (entries.findAny().isPresent()) {
                throw new ScaffoldException("Target directory is not empty: " + target);
            }
        }
    }

    private static void makeExecutable(Path target) throws IOException {
        try {
            Set<PosixFilePermission> permissions = Files.getPosixFilePermissions(target);
            permissions.add(PosixFilePermission.OWNER_EXECUTE);
            permissions.add(PosixFilePermission.GROUP_EXECUTE);
            permissions.add(PosixFilePermission.OTHERS_EXECUTE);
            Files.setPosixFilePermissions(target, permissions);
        } catch (UnsupportedOperationException ignored) {
            if (!target.toFile().setExecutable(true, false)) {
                throw new IOException("Cannot mark file executable: " + target);
            }
        }
    }

    private static void moveIntoPlace(Path source, Path target) throws IOException {
        try {
            Files.move(source, target, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ignored) {
            Files.move(source, target);
        }
    }

    private static void deleteTemporaryTree(Path temporary) {
        if (temporary == null || !Files.exists(temporary)) {
            return;
        }
        try (var paths = Files.walk(temporary)) {
            paths.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                    // Best-effort cleanup of a generator-owned temporary directory.
                }
            });
        } catch (IOException ignored) {
            // Best-effort cleanup of a generator-owned temporary directory.
        }
    }
}

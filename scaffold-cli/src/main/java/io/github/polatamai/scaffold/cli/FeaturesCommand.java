package io.github.polatamai.scaffold.cli;

import io.github.polatamai.scaffold.core.feature.FeatureRegistry;
import picocli.CommandLine.Command;

@Command(name = "features", description = "List optional infrastructure features.")
final class FeaturesCommand implements Runnable {

    @Override
    public void run() {
        FeatureRegistry.discover().optional().forEach(feature ->
                System.out.printf("%-10s %s%n", feature.id(), feature.displayName()));
    }
}

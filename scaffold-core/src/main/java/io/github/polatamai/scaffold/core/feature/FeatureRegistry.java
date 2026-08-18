package io.github.polatamai.scaffold.core.feature;

import io.github.polatamai.scaffold.core.ScaffoldException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

public final class FeatureRegistry {

    private static final Comparator<ScaffoldFeature> ORDERING = Comparator
            .comparingInt(ScaffoldFeature::order)
            .thenComparing(ScaffoldFeature::id);

    private final Map<String, ScaffoldFeature> features;

    public FeatureRegistry(Collection<ScaffoldFeature> discovered) {
        var sorted = discovered.stream().sorted(ORDERING).toList();
        var byId = new LinkedHashMap<String, ScaffoldFeature>();
        for (ScaffoldFeature feature : sorted) {
            ScaffoldFeature existing = byId.putIfAbsent(feature.id(), feature);
            if (existing != null) {
                throw new ScaffoldException("Duplicate scaffold feature id: " + feature.id());
            }
        }
        if (byId.values().stream().noneMatch(ScaffoldFeature::required)) {
            throw new ScaffoldException("No required base feature was discovered.");
        }
        this.features = Map.copyOf(byId);
    }

    public static FeatureRegistry discover() {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        var discovered = ServiceLoader.load(ScaffoldFeature.class, loader).stream()
                .map(ServiceLoader.Provider::get)
                .toList();
        return new FeatureRegistry(discovered);
    }

    public List<ScaffoldFeature> all() {
        return features.values().stream().sorted(ORDERING).toList();
    }

    public List<ScaffoldFeature> optional() {
        return all().stream().filter(feature -> !feature.required()).toList();
    }

    public List<ScaffoldFeature> select(Set<String> requestedIds) {
        List<String> unknown = requestedIds.stream().filter(id -> !features.containsKey(id)).sorted().toList();
        if (!unknown.isEmpty()) {
            throw new ScaffoldException("Unknown features: " + String.join(", ", unknown));
        }
        List<ScaffoldFeature> selected = new ArrayList<>();
        for (ScaffoldFeature feature : all()) {
            if (feature.required() || requestedIds.contains(feature.id())) {
                selected.add(feature);
            }
        }
        return List.copyOf(selected);
    }
}

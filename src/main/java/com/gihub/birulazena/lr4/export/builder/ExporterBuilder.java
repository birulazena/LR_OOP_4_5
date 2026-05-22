package com.gihub.birulazena.lr4.export.builder;

import com.gihub.birulazena.lr4.export.Exporter;
import com.gihub.birulazena.lr4.export.modifier.ExportDecoratorStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExporterBuilder {

    private final Exporter baseExporter;

    private final List<ExportDecoratorStrategy> availableStrategies;

    private final List<String> requestedOptions = new ArrayList<>();

    public ExporterBuilder(Exporter baseExporter, List<ExportDecoratorStrategy> availableStrategies) {
        this.baseExporter = baseExporter;
        this.availableStrategies = availableStrategies;
    }

    public ExporterBuilder addOptions(List<String> options) {
        if(options != null) {
            for (String option : options) {
                if (option != null && !option.isBlank()) {
                    this.requestedOptions.add(option.toLowerCase());
                }
            }
        }
        return this;
    }

    public Exporter build() {
        return availableStrategies.stream()
                .filter(strategy -> requestedOptions.contains(strategy.getOptionName().toLowerCase()))
                .sorted(Comparator.comparingInt(ExportDecoratorStrategy::getPriority))
                .reduce(baseExporter,
                        (currentExporter, strategy) -> strategy.decorate(currentExporter),
                        (e1, e2) -> e2);
    }
}

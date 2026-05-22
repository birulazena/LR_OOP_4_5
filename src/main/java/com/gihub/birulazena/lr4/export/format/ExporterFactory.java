package com.gihub.birulazena.lr4.export.format;

import com.gihub.birulazena.lr4.export.Exporter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ExporterFactory {

    private final Map<String, BaseExporterStrategy> strategies;

    public ExporterFactory(List<BaseExporterStrategy> exporterList) {
        this.strategies = exporterList.stream()
                .collect(Collectors.toMap(
                        BaseExporterStrategy::getSupportedFormat,
                        strategy -> strategy
                ));
    }

    public Exporter getBaseExporter(String format) {
        String normalizedFormat = format == null ? "" : format.toLowerCase();

        return Optional.ofNullable(strategies.get(normalizedFormat))
                .orElseThrow(() -> new IllegalArgumentException("No exporter for type: " + format));
    }

}

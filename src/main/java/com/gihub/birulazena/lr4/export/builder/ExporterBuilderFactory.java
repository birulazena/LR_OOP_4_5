package com.gihub.birulazena.lr4.export.builder;

import com.gihub.birulazena.lr4.export.Exporter;
import com.gihub.birulazena.lr4.export.format.ExporterFactory;
import com.gihub.birulazena.lr4.export.modifier.ExportDecoratorStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ExporterBuilderFactory {

    private final ExporterFactory baseExporterFactory;

    private final List<ExportDecoratorStrategy> decoratorStrategies;

    public ExporterBuilder createBuilder(String format) {
        Exporter baseExporter = baseExporterFactory.getBaseExporter(format);
        return new ExporterBuilder(baseExporter, decoratorStrategies);
    }

}

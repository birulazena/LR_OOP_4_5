package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;
import org.springframework.stereotype.Component;

@Component
public class ZipDecoratorStrategy implements ExportDecoratorStrategy {
    @Override
    public String getOptionName() {
        return "zip";
    }

    @Override
    public int getPriority() {
        return 10;
    }

    @Override
    public Exporter decorate(Exporter exporter) {
        return new ZipDecorator(exporter);
    }
}

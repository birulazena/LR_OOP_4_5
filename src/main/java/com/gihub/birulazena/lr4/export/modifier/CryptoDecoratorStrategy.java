package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;
import org.springframework.stereotype.Component;

@Component
public class CryptoDecoratorStrategy implements ExportDecoratorStrategy {
    @Override
    public String getOptionName() {
        return "crypto";
    }

    @Override
    public int getPriority() {
        return 20;
    }

    @Override
    public Exporter decorate(Exporter exporter) {
        return new CryptoDecorator(exporter);
    }
}

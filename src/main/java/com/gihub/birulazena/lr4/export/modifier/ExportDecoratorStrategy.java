package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;

public interface ExportDecoratorStrategy {

    String getOptionName();

    int getPriority();

    Exporter decorate(Exporter exporter);
}

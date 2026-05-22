package com.gihub.birulazena.lr4.export.format;

import com.gihub.birulazena.lr4.export.Exporter;

public interface BaseExporterStrategy extends Exporter {
    String getSupportedFormat();
}

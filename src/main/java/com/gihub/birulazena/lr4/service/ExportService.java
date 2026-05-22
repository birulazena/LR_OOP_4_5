package com.gihub.birulazena.lr4.service;

import com.gihub.birulazena.lr4.export.Exporter;
import com.gihub.birulazena.lr4.export.builder.ExporterBuilder;
import com.gihub.birulazena.lr4.export.builder.ExporterBuilderFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExportService {

    private final ExporterBuilderFactory exporterBuilderFactory;

    public byte[] exportData(Object data, String format, List<String> options) {
        ExporterBuilder builder = exporterBuilderFactory.createBuilder(format);
        Exporter exporter = builder.addOptions(options).build();
        return exporter.export(data);
    }

}

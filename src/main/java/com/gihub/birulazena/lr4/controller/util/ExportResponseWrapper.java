package com.gihub.birulazena.lr4.controller.util;

import com.gihub.birulazena.lr4.service.ExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExportResponseWrapper {

    private final ExportService exportService;

    public ExportResponseBuilder wrap(Object data) {
        return new ExportResponseBuilder(exportService, data);
    }
}
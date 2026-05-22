package com.gihub.birulazena.lr4.controller.util;

import com.gihub.birulazena.lr4.service.ExportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class ExportResponseBuilder {

    private final ExportService exportService;
    private final Object data;

    private String format = null;
    private List<String> options = null;
    private String baseFileName = "export";
    private HttpStatus status = HttpStatus.OK;

    public ExportResponseBuilder(ExportService exportService, Object data) {
        this.exportService = exportService;
        this.data = data;
    }

    public ExportResponseBuilder format(String format) {
        if (format != null) this.format = format;
        return this;
    }

    public ExportResponseBuilder options(List<String> options) {
        this.options = options;
        return this;
    }

    public ExportResponseBuilder fileName(String baseFileName) {
        if (baseFileName != null) this.baseFileName = baseFileName;
        return this;
    }

    public ExportResponseBuilder status(HttpStatus status) {
        if (status != null) this.status = status;
        return this;
    }

    public ResponseEntity<?> build() {
        boolean isFileRequested = (format != null) ||
                (options != null && !options.isEmpty());

        if (!isFileRequested) {
            return ResponseEntity.status(status).body(data);
        }

        String actualFormat = (format != null) ? format : "json";
        byte[] fileBytes = exportService.exportData(data, actualFormat, options);

        String extension = (options != null && options.contains("zip")) ? "zip" : actualFormat;
        String fileName = baseFileName + "_export." + extension;

        return ResponseEntity.status(status)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileBytes);
    }
}
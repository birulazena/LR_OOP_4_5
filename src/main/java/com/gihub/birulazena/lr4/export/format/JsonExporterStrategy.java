package com.gihub.birulazena.lr4.export.format;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class JsonExporterStrategy implements BaseExporterStrategy {

    private final ObjectMapper objectMapper;

    @Override
    public byte[] export(Object data) {
        return objectMapper.writeValueAsBytes(data);
    }

    @Override
    public String getSupportedFormat() {
        return "json";
    }
}

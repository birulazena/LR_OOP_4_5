package com.gihub.birulazena.lr4.parser;

import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JsonParserStrategy implements FileParserStrategy{

    private final ObjectMapper objectMapper;

    @Override
    public List<CreateShipmentRequestDto> parse(MultipartFile multipartFile) {
        try {
            return objectMapper
                    .readerFor(new TypeReference<List<CreateShipmentRequestDto>>() {})
                    .with(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
                    .readValue(multipartFile.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException("Error parsing json");
        }
    }

    @Override
    public String getSupportedExtension() {
        return "json";
    }
}

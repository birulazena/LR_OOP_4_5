package com.gihub.birulazena.lr4.parser;

import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class XmlParserStrategy implements FileParserStrategy{

    private final XmlMapper xmlMapper;

    @Override
    public List<CreateShipmentRequestDto> parse(MultipartFile multipartFile) {
        try {
            return xmlMapper
                    .readerFor(new TypeReference<List<CreateShipmentRequestDto>>() {})
                    .with(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
                    .readValue(multipartFile.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException("Error parsing xml");
        }
    }

    @Override
    public String getSupportedExtension() {
        return "xml";
    }
}

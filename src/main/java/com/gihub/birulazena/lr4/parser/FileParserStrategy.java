package com.gihub.birulazena.lr4.parser;

import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileParserStrategy {

    List<CreateShipmentRequestDto> parse(MultipartFile multipartFile);
    String getSupportedExtension();
}

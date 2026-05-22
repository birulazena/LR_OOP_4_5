package com.gihub.birulazena.lr4.service;

import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import com.gihub.birulazena.lr4.parser.FileParserStrategy;
import com.gihub.birulazena.lr4.parser.ParserStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FileParsingService {

    private final ParserStrategyFactory parserStrategyFactory;

    public List<CreateShipmentRequestDto> parseFile(MultipartFile file) {
        String filename = file.getOriginalFilename();
        if(filename == null || !filename.contains(".")) {
            throw new IllegalArgumentException("File doesn't have extension");
        }

        String extension = filename.substring(filename.lastIndexOf(".") + 1);

        FileParserStrategy parser = parserStrategyFactory.getParserStrategy(extension);

        return parser.parse(file);
    }

}

package com.gihub.birulazena.lr4.controller;

import com.gihub.birulazena.lr4.controller.util.ExportResponseWrapper;
import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import com.gihub.birulazena.lr4.parser.ParserStrategyFactory;
import com.gihub.birulazena.lr4.service.ExportService;
import com.gihub.birulazena.lr4.service.FileParsingService;
import com.gihub.birulazena.lr4.service.ShipmentService;
import com.gihub.birulazena.lr4.dto.response.CreateShipmentResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    private final ExportResponseWrapper responseWrapper;

    private final FileParsingService fileParsingService;

    @PostMapping
    public ResponseEntity<?> createShipment(
            @RequestBody CreateShipmentRequestDto requestDto,
            @RequestParam(required = false) String format,
            @RequestParam(required = false) List<String> options
            ) {

        CreateShipmentResponseDto responseDto = shipmentService.createShipment(requestDto);

        return responseWrapper.wrap(responseDto)
                .format(format)
                .options(options)
                .fileName("shipments")
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createShipmentFromFile(
            @RequestParam("file")MultipartFile file,
            @RequestParam(required = false) String format,
            @RequestParam(required = false) List<String> options
            ) {

        List<CreateShipmentRequestDto> requestDtos = fileParsingService.parseFile(file);

        List<CreateShipmentResponseDto> responseDtos = requestDtos.stream()
                .map(shipmentService::createShipment)
                .toList();

        return responseWrapper.wrap(responseDtos)
                .format(format)
                .options(options)
                .fileName("shipments")
                .status(HttpStatus.CREATED)
                .build();
    }

}

package com.gihub.birulazena.lr4.controller;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.dto.response.TransportResponseDto;
import com.gihub.birulazena.lr4.service.TransportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/transports")
@RequiredArgsConstructor
public class TransportController {

    private final TransportService transportService;

    @GetMapping
    public ResponseEntity<List<TransportResponseDto>> searchTransports(
            TransportSearchCriteria transportSearchCriteria
    ) {
        List<TransportResponseDto> result = transportService.searchTransports(transportSearchCriteria);
        return ResponseEntity.ok(result);
    }
}

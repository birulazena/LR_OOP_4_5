package com.gihub.birulazena.lr4.service;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.dto.response.TransportResponseDto;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.mapper.TransportMapper;
import com.gihub.birulazena.lr4.repository.TransportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransportService {

    private final TransportRepository transportRepository;

    private final TransportMapper transportMapper;

    public List<TransportResponseDto> searchTransports(TransportSearchCriteria criteria) {

        List<TransportEntity> entities = transportRepository.findAll(criteria);

        return entities.stream()
                .map(transportMapper::toTransportResponseDto)
                .collect(Collectors.toList());
    }

}

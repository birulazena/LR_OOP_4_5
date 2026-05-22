package com.gihub.birulazena.lr4.mapper;

import com.gihub.birulazena.lr4.dto.response.TransportResponseDto;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransportMapper {

    TransportResponseDto toTransportResponseDto(TransportEntity transportEntity);

}

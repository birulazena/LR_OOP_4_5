package com.gihub.birulazena.lr4.mapper;

import com.gihub.birulazena.lr4.dto.response.CreateShipmentResponseDto;
import com.gihub.birulazena.lr4.dto.response.ShipmentItemResponseDto;
import com.gihub.birulazena.lr4.entity.Shipment;
import com.gihub.birulazena.lr4.entity.ShipmentItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ShipmentMapper {

    @Mapping(target = "transportName", source = "transport.name")
    @Mapping(target = "items", source = "shipmentItems")
    CreateShipmentResponseDto toCreateShipmentResponseDto(Shipment shipment);

    @Mapping(target = "cargoId", source = "cargo.id")
    @Mapping(target = "cargoName", source = "cargo.name")
    @Mapping(target = "weight", source = "totalWeight")
    @Mapping(target = "totalItemPrice", expression = "java(item.calculatePrice())")
    ShipmentItemResponseDto toShipmentItemResponseDto(ShipmentItem item);
}

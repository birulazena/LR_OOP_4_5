package com.gihub.birulazena.lr4.dto.request;

import com.gihub.birulazena.lr4.entity.transport.TransportType;

import java.math.BigDecimal;
import java.util.Map;

public record CreateShipmentRequestDto(Double distance,
                                       Long transportId,
                                       Map<Long, Integer> cargoItems) {
}

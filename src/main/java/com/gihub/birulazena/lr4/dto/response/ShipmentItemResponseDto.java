package com.gihub.birulazena.lr4.dto.response;

import java.math.BigDecimal;

public record ShipmentItemResponseDto(
        Long cargoId,
        String cargoName,
        BigDecimal weight,
        BigDecimal totalItemPrice
) {}

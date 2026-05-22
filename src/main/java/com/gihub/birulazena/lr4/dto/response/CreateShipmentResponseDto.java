package com.gihub.birulazena.lr4.dto.response;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public record CreateShipmentResponseDto(Long id,
                                        String transportName,
                                        Double distance,
                                        BigDecimal totalPrice,
                                        Duration deliveryTime,
                                        List<ShipmentItemResponseDto> items
                                        ) {
}

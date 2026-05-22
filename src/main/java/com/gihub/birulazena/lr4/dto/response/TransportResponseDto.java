package com.gihub.birulazena.lr4.dto.response;

import java.math.BigDecimal;

public record TransportResponseDto(Long id,
                                   String name,
                                   BigDecimal costPerKm,
                                   Double speed,
                                   String transportType) {
}

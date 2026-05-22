package com.gihub.birulazena.lr4.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransportSearchCriteria {

    private String name;

    private BigDecimal minCost;

    private BigDecimal maxCost;

    private Double minSpeed;

    private Double maxSpeed;

    private List<String> sortOptions;
}

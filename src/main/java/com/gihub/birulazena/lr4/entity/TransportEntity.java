package com.gihub.birulazena.lr4.entity;

import com.gihub.birulazena.lr4.entity.transport.TransportType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransportEntity {

    private Long id;

    private String name;

    private BigDecimal costPerKm;

    private Double speed;

    private TransportType transportType;
}

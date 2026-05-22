package com.gihub.birulazena.lr4.entity.transport;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public class WaterTransport implements Transport {

    private Long id;

    private String name;

    private BigDecimal costPerKm;

    private Double speed;

    @Builder
    private WaterTransport(Long id, String name, BigDecimal costPerKm, Double speed) {
        Objects.requireNonNull(name, "Название транспорта не может быть null");
        Objects.requireNonNull(costPerKm, "Цена за км не может быть null");
        Objects.requireNonNull(speed, "Скорость не может быть null");

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название транспорта не может быть пустым");
        }
        if (costPerKm.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Цена за км не может быть отрицательной");
        }
        if (speed <= 0) {
            throw new IllegalArgumentException("Скорость должна быть строго больше нуля");
        }

        this.id = id;
        this.name = name;
        this.costPerKm = costPerKm;
        this.speed = speed;
    }
}

package com.gihub.birulazena.lr4.entity;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public class Cargo {

    private Long id;

    private String name;

    private BigDecimal weightPerUnit;

    private BigDecimal costPerKg;

    @Builder
    private Cargo(Long id, String name, BigDecimal weightPerUnit, BigDecimal costPerKg) {

        Objects.requireNonNull(name, "Имя не может быть null");
        if (name.trim().isEmpty()) throw new IllegalArgumentException("Имя пустое");
        if (weightPerUnit == null || weightPerUnit.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Вес должен быть больше 0");
        }
        if (costPerKg == null || costPerKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }

        this.id = id;
        this.name = name;
        this.weightPerUnit = weightPerUnit;
        this.costPerKg = costPerKg;
    }
}

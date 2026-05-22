package com.gihub.birulazena.lr4.entity;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public class ShipmentItem {

    private Cargo cargo;

    private Integer quantity;

    private BigDecimal totalWeight;

    public ShipmentItem(Cargo cargo, Integer quantity) {
        Objects.requireNonNull(cargo, "Груз не может быть null");
        Objects.requireNonNull(quantity, "Количество не может быть null");

        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше нуля");
        }

        this.cargo = cargo;
        this.quantity = quantity;

        calculateWeight();
    }

    private void calculateWeight() {
        this.totalWeight = cargo.getWeightPerUnit()
                .multiply(BigDecimal.valueOf(quantity));
    }

    public BigDecimal calculatePrice() {
        return cargo.getCostPerKg().multiply(totalWeight);
    }
}

package com.gihub.birulazena.lr4.entity;

import com.gihub.birulazena.lr4.entity.transport.Transport;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
public class Shipment {

    private Long id;

    private Double distance;

    private Transport transport;

    private List<ShipmentItem> shipmentItems = new ArrayList<>();

    private BigDecimal totalPrice = BigDecimal.ZERO;

    private Duration deliveryTime = Duration.ZERO;

    @Builder
    private Shipment(Long id, Double distance, Transport transport) {
        Objects.requireNonNull(distance, "Дистанция не может быть null");
        if (distance <= 0) {
            throw new IllegalArgumentException("Дистанция должна быть строго больше нуля");
        }
        Objects.requireNonNull(transport, "Транспорт не может быть null");

        this.id = id;
        this.distance = distance;
        this.transport = transport;
    }

    public void addCargoItem(Cargo cargo, Integer quantity) {
        ShipmentItem newItem = new ShipmentItem(cargo, quantity);
        this.shipmentItems.add(newItem);

        calculateTotalPrice();
    }

    public void calculateTotalPrice() {
        BigDecimal totalCargosPrice = shipmentItems.stream()
                .map(ShipmentItem::calculatePrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal deliveryPrice = BigDecimal.valueOf(distance).multiply(transport.getCostPerKm());

        totalPrice = totalCargosPrice.add(deliveryPrice);
    }

    public void calculateDeliveryTime() {
        double hours = this.distance / transport.getSpeed();
        long totalMinutes = (long) (hours * 60);
        this.deliveryTime = Duration.ofMinutes(totalMinutes);
    }
}
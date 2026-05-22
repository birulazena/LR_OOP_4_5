package com.gihub.birulazena.lr4.repository;

import com.gihub.birulazena.lr4.entity.Shipment;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ShipmentRepositoryImpl implements ShipmentRepository{

    private final Map<Long, Shipment> shipments = new HashMap<>();
    private long idCounter = 1; // Простой счетчик

    @Override
    public Shipment save(Shipment shipment) {
        try {
            var field = shipment.getClass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(shipment, idCounter++);

            shipments.put(shipment.getId(), shipment);
        } catch (Exception e) {}
        return shipment;
    }
}

package com.gihub.birulazena.lr4.repository;

import com.gihub.birulazena.lr4.entity.Cargo;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class CargoRepositoryImpl implements CargoRepository{

    private final Map<Long, Cargo> cargoStorage = Map.of(
            1L, Cargo.builder()
                    .id(1L)
                    .name("Электроника")
                    .weightPerUnit(new BigDecimal("1.5"))
                    .costPerKg(new BigDecimal("50.0"))
                    .build(),
            2L, Cargo.builder()
                    .id(2L)
                    .name("Одежда")
                    .weightPerUnit(new BigDecimal("0.8"))
                    .costPerKg(new BigDecimal("20.0"))
                    .build(),
            3L, Cargo.builder()
                    .id(3L)
                    .name("Оборудование")
                    .weightPerUnit(new BigDecimal("120.0"))
                    .costPerKg(new BigDecimal("15.0"))
                    .build(),
            4L, Cargo.builder()
                    .id(4L)
                    .name("Скоропортящиеся продукты")
                    .weightPerUnit(new BigDecimal("10.0"))
                    .costPerKg(new BigDecimal("100.0"))
                    .build()
    );

    @Override
    public Cargo getById(Long id) {
        Cargo cargo = cargoStorage.get(id);
        if (cargo == null) {
            throw new IllegalArgumentException("Товар с ID " + id + " не найден в справочнике номенклатуры.");
        }
        return cargo;
    }
}

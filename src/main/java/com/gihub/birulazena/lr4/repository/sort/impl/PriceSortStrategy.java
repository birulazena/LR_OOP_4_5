package com.gihub.birulazena.lr4.repository.sort.impl;

import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.repository.sort.TransportSortStrategy;
import org.springframework.stereotype.Component;

import java.util.Comparator;

@Component
public class PriceSortStrategy implements TransportSortStrategy {

    @Override
    public boolean supports(String fieldName) {
        return "price".equalsIgnoreCase(fieldName);
    }

    @Override
    public Comparator<TransportEntity> getComparator() {
        return Comparator.comparing(TransportEntity::getCostPerKm);
    }
}

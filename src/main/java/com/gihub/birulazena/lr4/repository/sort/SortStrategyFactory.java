package com.gihub.birulazena.lr4.repository.sort;

import com.gihub.birulazena.lr4.entity.TransportEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SortStrategyFactory {

    private final List<TransportSortStrategy> sortStrategies;

    public Comparator<TransportEntity> getComparator(String filed) {
        return sortStrategies.stream()
                .filter(strategy -> strategy.supports(filed))
                .findFirst()
                .map(TransportSortStrategy::getComparator)
                .orElseThrow(() -> new IllegalArgumentException("Sorted by filed " + filed + " is not supported"));
    }

}

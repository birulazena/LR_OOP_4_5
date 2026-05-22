package com.gihub.birulazena.lr4.repository.sort;

import com.gihub.birulazena.lr4.entity.TransportEntity;

import java.util.Comparator;

public interface TransportSortStrategy {
    boolean supports(String fieldName);
    Comparator<TransportEntity> getComparator();
}

package com.gihub.birulazena.lr4.repository.filter.impl;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.repository.filter.TransportFilter;
import org.springframework.stereotype.Component;

import java.util.function.Predicate;

@Component
public class MinCostFilter implements TransportFilter {

    @Override
    public boolean isApplicable(TransportSearchCriteria criteria) {
        return criteria != null && criteria.getMinCost() != null;
    }

    @Override
    public Predicate<TransportEntity> toPredicate(TransportSearchCriteria criteria) {
        return entity -> entity.getCostPerKm().compareTo(criteria.getMinCost()) >= 0;
    }
}

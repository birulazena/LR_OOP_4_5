package com.gihub.birulazena.lr4.repository.filter;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.entity.TransportEntity;

import java.util.function.Predicate;

public interface TransportFilter {
    boolean isApplicable(TransportSearchCriteria criteria);

    Predicate<TransportEntity> toPredicate(TransportSearchCriteria criteria);
}

package com.gihub.birulazena.lr4.repository.filter;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
@RequiredArgsConstructor
public class TransportFilterManager {

    private final List<TransportFilter> filters;

    public Predicate<TransportEntity> buildCombinedPredicate(TransportSearchCriteria criteria) {
        if (criteria == null)
            return entity -> true;

        return filters.stream()
                .filter(f -> f.isApplicable(criteria))
                .map(f -> f.toPredicate(criteria))
                .reduce(Predicate::and)
                .orElse(entity -> true);
    }

}

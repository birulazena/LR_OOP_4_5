package com.gihub.birulazena.lr4.repository;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.entity.transport.TransportType;
import com.gihub.birulazena.lr4.exception.InvalidTransportIdException;
import com.gihub.birulazena.lr4.exception.TransportNotFound;
import com.gihub.birulazena.lr4.repository.filter.TransportFilterManager;
import com.gihub.birulazena.lr4.repository.sort.SortStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class TransportRepositoryImpl implements TransportRepository{

    private final TransportFilterManager transportFilterManager;

    private final SortStrategyFactory sortStrategyFactory;

    private final Map<Long, TransportEntity> transportMap = Map.of(
            1L, new TransportEntity(1L, "Грузовик", new BigDecimal("15.0"), 80.0, TransportType.LAND),
            2L, new TransportEntity(2L, "Поезд", new BigDecimal("5.0"), 60.0, TransportType.LAND),
            3L, new TransportEntity(3L, "Танкер", new BigDecimal("2.0"), 35.0, TransportType.WATER),
            4L, new TransportEntity(4L, "Самолет", new BigDecimal("150.0"), 850.0, TransportType.AIR),
            5L, new TransportEntity(5L, "Вертолет", new BigDecimal("200.0"), 250.0, TransportType.AIR)
    );

    @Override
    public TransportEntity getById(Long id) {
        if (id == null) {
            throw new InvalidTransportIdException("Transport ID cannot be null");
        }

        TransportEntity entity = transportMap.get(id);

        if (entity == null) {
            throw new TransportNotFound("Транспорт с ID " + id + " не найден в справочнике.");
        }

        return entity;
    }

    @Override
    public List<TransportEntity> findAll(TransportSearchCriteria criteria) {

        Predicate<TransportEntity> combinedPredicate = transportFilterManager.buildCombinedPredicate(criteria);

        Comparator<TransportEntity> combinedComparator = buildChainComparator(criteria.getSortOptions());

        Stream<TransportEntity> stream = transportMap.values().stream()
                .filter(combinedPredicate);

        if (combinedComparator != null) {
            stream = stream.sorted(combinedComparator);
        }

        return stream.collect(Collectors.toList());
    }

    private Comparator<TransportEntity> buildChainComparator(List<String> sortOptions) {
        if(sortOptions == null || sortOptions.isEmpty())
            return null;

        Comparator<TransportEntity> chain = null;

        for (String sortOption : sortOptions) {
            String[] parts = sortOption.split(":");
            String filed = parts[0];
            boolean isDesc = parts.length > 1 && parts[1].equalsIgnoreCase("desc");

            Comparator<TransportEntity> stepComparator = sortStrategyFactory.getComparator(filed);

            if (isDesc) {
                stepComparator = stepComparator.reversed();
            }

            if (chain == null) {
                chain = stepComparator;
            } else {
                chain = chain.thenComparing(stepComparator);
            }
        }
        return chain;
    }
}

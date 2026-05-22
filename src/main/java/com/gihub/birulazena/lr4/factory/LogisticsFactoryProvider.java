package com.gihub.birulazena.lr4.factory;

import com.gihub.birulazena.lr4.entity.transport.TransportType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class LogisticsFactoryProvider {

    private final Map<TransportType, LogisticsFactory> factoryMap;

    @Autowired
    public LogisticsFactoryProvider(List<LogisticsFactory> factories) {
        this.factoryMap = factories.stream()
                .collect(Collectors.toMap(
                        LogisticsFactory::getSupportedType,
                        factory -> factory
                ));
    }

    public LogisticsFactory getFactory(TransportType transportType) {
        return Optional.ofNullable(factoryMap.get(transportType))
                .orElseThrow(() -> new IllegalArgumentException("Нет фабрики для типа: " + transportType));
    }
}

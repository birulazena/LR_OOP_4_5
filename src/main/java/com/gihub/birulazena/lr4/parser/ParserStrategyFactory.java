package com.gihub.birulazena.lr4.parser;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ParserStrategyFactory {

    private final Map<String, FileParserStrategy> strategies;

    public ParserStrategyFactory(List<FileParserStrategy> strategies) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(
                        FileParserStrategy::getSupportedExtension,
                        strategy -> strategy
                ));
    }

    public FileParserStrategy getParserStrategy(String key) {
        String normalizedKey = key == null ? "" : key.toLowerCase();

        return Optional.ofNullable(strategies.get(normalizedKey))
                .orElseThrow(() -> new IllegalArgumentException("No parser for type: " + key));
    }
}

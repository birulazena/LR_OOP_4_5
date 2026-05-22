package com.gihub.birulazena.lr4.export.format;

import com.gihub.birulazena.lr4.dto.response.CreateShipmentResponseDto;
import com.gihub.birulazena.lr4.dto.response.ShipmentItemResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.dataformat.csv.CsvMapper;
import tools.jackson.dataformat.csv.CsvSchema;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CsvExporterStrategy implements BaseExporterStrategy {

    private final CsvMapper csvMapper;

    @Override
    public byte[] export(Object data) {
        try {
            Collection<?> collectionData;
            if(data instanceof Collection<?>) {
                collectionData = (Collection<?>) data;
            } else {
                collectionData = List.of(data);
            }

            List<FlatCsvRow> flatCsvRows = new ArrayList<>();

            for (Object item : collectionData) {
                if (item instanceof CreateShipmentResponseDto dto) {
                    if(dto.items() == null || dto.items().isEmpty()) {
                        flatCsvRows.add(createFlatRow(dto, null));
                    } else {
                        for (ShipmentItemResponseDto cargoItem : dto.items()) {
                            flatCsvRows.add(createFlatRow(dto, cargoItem));
                        }
                    }
                } else {
                    throw new IllegalArgumentException("CsvExporterStrategy supports only CreateShipmentResponseDto");
                }
            }

            CsvSchema schema = csvMapper.schemaFor(FlatCsvRow.class).withHeader();
            return csvMapper.writer(schema).writeValueAsBytes(flatCsvRows);
        } catch (JacksonException e) {
            throw new RuntimeException("Error generating CSV file ", e);
        }
    }

    @Override
    public String getSupportedFormat() {
        return "csv";
    }

    private FlatCsvRow createFlatRow(CreateShipmentResponseDto dto, ShipmentItemResponseDto item) {
        return new FlatCsvRow(
                dto.id(),
                dto.transportName(),
                dto.distance(),
                dto.totalPrice(),
                dto.deliveryTime() != null ? dto.deliveryTime().toHours() : null,
                item != null ? item.cargoId() : null,
                item != null ? item.cargoName() : null,
                item != null ? item.totalItemPrice() : null,
                item != null ? item.weight() : null
        );
    }

    private record FlatCsvRow(
            Long shipmentId,
            String transportName,
            Double distance,
            BigDecimal totalPrice,
            Long deliveryTimeHours,
            Long cargoId,
            String cargoName,
            BigDecimal totalItemPrice,
            BigDecimal weight
    ) {}
}

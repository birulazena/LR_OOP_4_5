package com.gihub.birulazena.lr4.parser;

import tools.jackson.dataformat.csv.CsvMapper;
import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import com.gihub.birulazena.lr4.entity.transport.TransportType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.MappingIterator;
import tools.jackson.dataformat.csv.CsvSchema;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CsvParserStrategy implements FileParserStrategy{

    private final CsvMapper csvMapper;

    @Override
    public List<CreateShipmentRequestDto> parse(MultipartFile multipartFile) {
        try {
            CsvSchema csvSchema = CsvSchema.emptySchema().withHeader();

            MappingIterator<CsvRow> iterator = csvMapper
                    .readerFor(CsvRow.class)
                    .with(csvSchema)
                    .readValues(multipartFile.getInputStream());

            Double distance = null;
            Long transportId = null;
            Map<Long, Integer> cargoMap = new HashMap<>();

            while (iterator.hasNext()) {
                CsvRow row = iterator.next();

                if (distance == null) {
                    distance = row.distance();
                    transportId = row.transportId();
                }
                cargoMap.put(row.cargoId(), row.quantity());
            }

            CreateShipmentRequestDto shipment = new CreateShipmentRequestDto(distance, transportId, cargoMap);

            return List.of(shipment);
        } catch (IOException e) {
            throw new RuntimeException("Error parsing csv");
        }
    }

    @Override
    public String getSupportedExtension() {
        return "csv";
    }

    private record CsvRow(
            Double distance,
            TransportType transportType,
            Long transportId,
            Long cargoId,
            Integer quantity
    ) {}
}

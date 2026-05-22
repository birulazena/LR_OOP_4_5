package com.gihub.birulazena.lr4.service;

import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import com.gihub.birulazena.lr4.dto.response.CreateShipmentResponseDto;
import com.gihub.birulazena.lr4.entity.Cargo;
import com.gihub.birulazena.lr4.entity.Shipment;
import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.entity.transport.Transport;
import com.gihub.birulazena.lr4.factory.LogisticsFactory;
import com.gihub.birulazena.lr4.factory.LogisticsFactoryProvider;
import com.gihub.birulazena.lr4.mapper.ShipmentMapper;
import com.gihub.birulazena.lr4.repository.CargoRepository;
import com.gihub.birulazena.lr4.repository.ShipmentRepository;
import com.gihub.birulazena.lr4.repository.TransportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final LogisticsFactoryProvider logisticsFactoryProvider;
    private final CargoRepository cargoRepository;
    private final TransportRepository transportRepository;
    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;

    public CreateShipmentResponseDto createShipment(CreateShipmentRequestDto dto) {

        TransportEntity transportEntity = transportRepository.getById(dto.transportId());

        LogisticsFactory logisticsFactory = logisticsFactoryProvider.getFactory(transportEntity.getTransportType());

        Transport transport = logisticsFactory.createTransport(transportEntity);

        Shipment shipment = Shipment.builder()
                .distance(dto.distance())
                .transport(transport)
                .build();

        dto.cargoItems().forEach((cargoId, quantity) -> {
            Cargo cargo = cargoRepository.getById(cargoId);
            shipment.addCargoItem(cargo, quantity);
        });

        shipment.calculateDeliveryTime();

        return shipmentMapper.toCreateShipmentResponseDto(shipmentRepository.save(shipment));
    }
}

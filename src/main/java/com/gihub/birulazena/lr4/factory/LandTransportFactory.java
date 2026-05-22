package com.gihub.birulazena.lr4.factory;

import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.entity.transport.LandTransport;
import com.gihub.birulazena.lr4.entity.transport.Transport;
import com.gihub.birulazena.lr4.entity.transport.TransportType;
import org.springframework.stereotype.Component;

@Component
public class LandTransportFactory implements LogisticsFactory {

    @Override
    public Transport createTransport(TransportEntity transportEntity) {
        return LandTransport.builder()
                .id(transportEntity.getId())
                .name(transportEntity.getName())
                .costPerKm(transportEntity.getCostPerKm())
                .speed(transportEntity.getSpeed())
                .build();
    }

    @Override
    public TransportType getSupportedType() {
        return TransportType.LAND;
    }
}

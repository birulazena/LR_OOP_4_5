package com.gihub.birulazena.lr4.factory;

import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.entity.transport.Transport;
import com.gihub.birulazena.lr4.entity.transport.TransportType;
import com.gihub.birulazena.lr4.entity.transport.WaterTransport;
import org.springframework.stereotype.Component;

@Component
public class WaterTransportFactory implements LogisticsFactory {

    @Override
    public Transport createTransport(TransportEntity transportEntity) {
        return WaterTransport.builder()
                .id(transportEntity.getId())
                .name(transportEntity.getName())
                .costPerKm(transportEntity.getCostPerKm())
                .speed(transportEntity.getSpeed())
                .build();
    }

    @Override
    public TransportType getSupportedType() {
        return TransportType.WATER;
    }
}

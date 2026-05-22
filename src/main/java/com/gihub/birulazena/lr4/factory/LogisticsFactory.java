package com.gihub.birulazena.lr4.factory;

import com.gihub.birulazena.lr4.entity.TransportEntity;
import com.gihub.birulazena.lr4.entity.transport.Transport;
import com.gihub.birulazena.lr4.entity.transport.TransportType;

import java.math.BigDecimal;

public interface LogisticsFactory {
    Transport createTransport(TransportEntity transportEntity);

    TransportType getSupportedType();
}

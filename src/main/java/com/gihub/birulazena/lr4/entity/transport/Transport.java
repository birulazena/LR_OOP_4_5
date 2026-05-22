package com.gihub.birulazena.lr4.entity.transport;

import java.math.BigDecimal;

public interface Transport {

    Long getId();

    String getName();

    BigDecimal getCostPerKm();

    Double getSpeed();
}

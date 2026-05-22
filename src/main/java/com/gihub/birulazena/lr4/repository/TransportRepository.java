package com.gihub.birulazena.lr4.repository;

import com.gihub.birulazena.lr4.dto.request.TransportSearchCriteria;
import com.gihub.birulazena.lr4.entity.TransportEntity;

import java.util.List;

public interface TransportRepository {

    TransportEntity getById(Long id);

    List<TransportEntity> findAll(TransportSearchCriteria criteria);
}

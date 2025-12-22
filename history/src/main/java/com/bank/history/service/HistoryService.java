package com.bank.history.service;

import com.bank.history.dto.HistoryDto;
import com.bank.history.enums.MicroserviceType;

import java.util.List;

public interface HistoryService {

    List<HistoryDto> getAggregatedHistory();

    List<HistoryDto> getHistoryByMicroservice(MicroserviceType microserviceType);

    List<HistoryDto> getAllHistory();
}

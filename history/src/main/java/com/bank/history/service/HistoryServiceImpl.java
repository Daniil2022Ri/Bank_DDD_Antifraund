package com.bank.history.service;

import com.bank.history.dto.HistoryDto;
import com.bank.history.enums.MicroserviceType;
import com.bank.history.exception.EntityNotFoundException;
import com.bank.history.mapper.HistoryMapper;
import com.bank.history.repository.HistoryRepository;
import com.bank.history.util.MockDataConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.LongStream;

@Slf4j
@Service
@Primary
@RequiredArgsConstructor
public class HistoryServiceImpl implements HistoryService {
    
    private final HistoryRepository historyRepository;
    private final HistoryMapper historyMapper;


    @Override
    public List<HistoryDto> getAggregatedHistory() {
        log.info("Mocking: Aggregating data from all audit tables");
        return LongStream.range(MockDataConstants.START_ID, MockDataConstants.START_ID + MockDataConstants.MOCK_RECORDS_COUNT)
                .mapToObj(i -> HistoryDto.builder()
                        .id(i)
                        .transferAuditId(MockDataConstants.AuditIdBase.TRANSFER_BASE + i)
                        .profileAuditId(MockDataConstants.AuditIdBase.PROFILE_BASE + i)
                        .accountAuditId(MockDataConstants.AuditIdBase.ACCOUNT_BASE + i)
                        .antiFraudAuditId(MockDataConstants.AuditIdBase.ANTI_FRAUD_BASE + i)
                        .publicBankInfoAuditId(MockDataConstants.AuditIdBase.PUBLIC_BANK_INFO_BASE + i)
                        .authorizationAuditId(MockDataConstants.AuditIdBase.AUTHORIZATION_BASE + i)
                        .build())
                .toList();
    }

    @Override
    public List<HistoryDto> getHistoryByMicroservice(MicroserviceType microserviceType) {
        log.info("Mocking: Filtering history for microservice: {}", microserviceType.getValue());

        HistoryDto mockDto = new HistoryDto();
        mockDto.setId(MockDataConstants.SingleServiceMockValues.MOCK_HISTORY_ID);

        switch (microserviceType) {
            case ACCOUNT -> mockDto.setAccountAuditId(MockDataConstants.SingleServiceMockValues.ACCOUNT_AUDIT_ID);
            case PROFILE -> mockDto.setProfileAuditId(MockDataConstants.SingleServiceMockValues.PROFILE_AUDIT_ID);
            case TRANSFER -> mockDto.setTransferAuditId(MockDataConstants.SingleServiceMockValues.TRANSFER_AUDIT_ID);
            case ANTI_FRAUD -> mockDto.setAntiFraudAuditId(MockDataConstants.SingleServiceMockValues.ANTI_FRAUD_AUDIT_ID);
            case AUTHORIZATION -> mockDto.setAuthorizationAuditId(MockDataConstants.SingleServiceMockValues.AUTHORIZATION_AUDIT_ID);
            case PUBLIC_BANK_INFO -> mockDto.setPublicBankInfoAuditId(MockDataConstants.SingleServiceMockValues.PUBLIC_BANK_INFO_AUDIT_ID);
            default -> throw new EntityNotFoundException("Data not found for: " + microserviceType.getValue());
        }

        return List.of(mockDto);
    }

    @Override
    public List<HistoryDto> getAllHistory() {
        log.info("Mocking: Getting all records from local history schema");
        return getAggregatedHistory();
    }
}

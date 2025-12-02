package com.bank.transfer.consumers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.services.AccountTransferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountTransferConsumer {

    private final AccountTransferService accountTransferService;

    @KafkaListener(topics = "${app.kafka.topics.transfer-account:transfer.account}")
    public void consumeAccountTransfer(AccountTransfer transfer) {
        log.info("Consuming account transfer: {}", transfer);
        try {
            AccountTransferDto dto = convertToDto(transfer);
            accountTransferService.create(dto);
        } catch (Exception e) {
            log.error("Failed to process account transfer: {}", transfer, e);
        }
    }

    private AccountTransferDto convertToDto(AccountTransfer entity) {
        return AccountTransferDto.builder()
                .accountNumber(entity.getAccountNumber())
                .amount(entity.getAmount())
                .purpose(entity.getPurpose())
                .accountDetailsId(entity.getAccountDetailsId())
                .build();
    }
}
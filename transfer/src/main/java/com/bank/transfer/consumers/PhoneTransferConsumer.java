package com.bank.transfer.consumers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.services.PhoneTransferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PhoneTransferConsumer {
    private final PhoneTransferService phoneTransferService;
    private final PhoneTransferMapper phoneTransferMapper;

    @KafkaListener(topics = "${app.kafka.topics.transfer-phone:transfer-phone}")
    public void consumePhoneTransfer(PhoneTransfer phoneTransfer) {
        log.info("Received phone transfer record: {}", phoneTransfer);
        PhoneTransferDto phoneTransferDto = phoneTransferMapper.toDto(phoneTransfer);
        phoneTransferService.create(phoneTransferDto);
    }
}

package com.bank.transfer.consumers;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.services.CardTransferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CardTransferConsumer {
    private final CardTransferService cardTransferService;
    private final CardTransferMapper cardTransferMapper;

    @KafkaListener(topics = "${app.kafka.topics.transfer-card:transfer-card}")
    public void consumeCardTransfer(CardTransfer cardTransfer) {
        log.info("Card transfer received: {}", cardTransfer.toString());
        CardTransferDto cardTransferDto = cardTransferMapper.toDto(cardTransfer);
        cardTransferService.create(cardTransferDto);

    }
}

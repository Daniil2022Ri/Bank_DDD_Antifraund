package com.bank.transfer.producer;

import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, AccountTransfer> accountTransferKafkaTemplate;
    private final KafkaTemplate<String, CardTransfer> cardTransferKafkaTemplate;
    private final KafkaTemplate<String, PhoneTransfer> phoneTransferKafkaTemplate;

    public void sendAccountTransfer(String topic, AccountTransfer transfer) {
        log.info("Sending AccountTransfer to topic '{}': {}", topic, transfer);

        accountTransferKafkaTemplate.send(topic, transfer)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send message to topic {}", topic, ex);
                    } else {
                        log.info("Successfully sent message with offset {}", result.getRecordMetadata().offset());
                    }
                });
    }

    public void sendCardTransfer(String topic, CardTransfer transfer) {
        log.info("Sending CardTransfer to topic '{}': {}", topic, transfer);

        cardTransferKafkaTemplate.send(topic, transfer)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send CardTransfer to topic {}", topic, ex);
                    } else {
                        log.info("Successfully sent CardTransfer with offset {}",
                                result.getRecordMetadata().offset());
                    }
                });
    }

    public void sendPhoneTransfer(String topic, PhoneTransfer transfer) {
        log.info("Sending PhoneTransfer to topic '{}': {}", topic, transfer);

        phoneTransferKafkaTemplate.send(topic, transfer)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send PhoneTransfer to topic {}", topic, ex);
                    } else {
                        log.info("Successfully sent PhoneTransfer with offset {}",
                                result.getRecordMetadata().offset());
                    }
                });
    }
}

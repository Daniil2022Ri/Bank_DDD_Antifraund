package com.bank.transfer.producer;

import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.*;

public class KafkaProducerServiceTest {
    private KafkaTemplate<String, AccountTransfer> accountTemplate;
    private KafkaTemplate<String, CardTransfer> cardTemplate;
    private KafkaTemplate<String, PhoneTransfer> phoneTemplate;

    private KafkaProducerService producerService;

    @BeforeEach
    public void setUp() {
        accountTemplate = mock(KafkaTemplate.class);
        cardTemplate = mock(KafkaTemplate.class);
        phoneTemplate = mock(KafkaTemplate.class);

        producerService = new KafkaProducerService(accountTemplate, cardTemplate, phoneTemplate);
    }

    @Test
    void sendCardTransfer_shouldCallKafkaTemplateSend() {
        String topic = "card-topic";
        AccountTransfer accountTransfer = new AccountTransfer();

        when(accountTemplate.send(topic, accountTransfer)).thenReturn(new CompletableFuture<>());

        producerService.sendAccountTransfer(topic,accountTransfer);

        verify(accountTemplate).send(topic, accountTransfer);
    }

    @Test
    void sendPhoneTransfer_shouldCallKafkaTemplateSend() {
        String topic = "phone-topic";

        CardTransfer cardTransfer = new CardTransfer();
        when(cardTemplate.send(topic, cardTransfer)).thenReturn(new CompletableFuture<>());
        producerService.sendCardTransfer(topic,cardTransfer);
        verify(cardTemplate).send(topic, cardTransfer);

    }


    @Test
    void sendAccountTransfer_shouldCallKafkaTemplateSend() {
        String topic = "account-transfer-topic";

        AccountTransfer accountTransfer = new AccountTransfer();
        when(accountTemplate.send(topic, accountTransfer)).thenReturn(new CompletableFuture<>());
        producerService.sendAccountTransfer(topic,accountTransfer);
        verify(accountTemplate).send(topic, accountTransfer);

    }


}

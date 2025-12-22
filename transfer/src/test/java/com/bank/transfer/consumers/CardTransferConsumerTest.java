package com.bank.transfer.consumers;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.services.CardTransferService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class CardTransferConsumerTest {

    @Test
    void consumeCardTransfer_ShouldMapAndCreate() {

        CardTransferService service = Mockito.mock(CardTransferService.class);
        CardTransferMapper mapper = Mockito.mock(CardTransferMapper.class);

        CardTransferConsumer consumer = new CardTransferConsumer(service, mapper);

        CardTransfer cardTransfer = new CardTransfer();
        cardTransfer.setId(100L);

        CardTransferDto dto = new CardTransferDto();
        dto.setId(100L);

        Mockito.when(mapper.toDto(cardTransfer)).thenReturn(dto);

        Mockito.when(service.create(dto)).thenReturn(dto);

        consumer.consumeCardTransfer(cardTransfer);

        Mockito.verify(mapper, Mockito.times(1)).toDto(cardTransfer);
        Mockito.verify(service, Mockito.times(1)).create(dto);
    }
}

package com.bank.transfer.consumers;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.services.PhoneTransferService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class PhoneTransferConsumerTest {

    @Test
    public void consumePhoneTransfer_ShouldMapAndCreate() {
        PhoneTransferService service = Mockito.mock(PhoneTransferService.class);
        PhoneTransferMapper mapper = Mockito.mock(PhoneTransferMapper.class);

        PhoneTransferConsumer consumer = new PhoneTransferConsumer(service, mapper);

        PhoneTransfer phoneTransfer = new PhoneTransfer();
        phoneTransfer.setId(100L);

        PhoneTransferDto phoneTransferDto = new PhoneTransferDto();
        phoneTransferDto.setId(100L);

        Mockito.when(mapper.toDto(phoneTransfer)).thenReturn(phoneTransferDto);
        Mockito.when(service.create(phoneTransferDto)).thenReturn(phoneTransferDto);
        consumer.consumePhoneTransfer(phoneTransfer);
        Mockito.verify(service, Mockito.times(1)).create(phoneTransferDto);
        Mockito.verify(service, Mockito.times(1)).create(phoneTransferDto);
    }
}

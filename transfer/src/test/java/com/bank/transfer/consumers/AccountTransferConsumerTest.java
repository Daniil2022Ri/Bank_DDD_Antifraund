package com.bank.transfer.consumers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.services.AccountTransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
public class AccountTransferConsumerTest {
    private AccountTransferConsumer consumer;
    private AccountTransferService accountTransferService;

    @BeforeEach
    void setUp() {
        accountTransferService = mock(AccountTransferService.class);
        consumer = new AccountTransferConsumer(accountTransferService);
    }

    @Test
    void consumeAccountTransfer_shouldConvertAndCallService() {
        AccountTransfer entity = new AccountTransfer();
        entity.setAccountNumber(123L);
        entity.setAmount(BigDecimal.valueOf(1000));
        entity.setPurpose("Payment");
        entity.setAccountDetailsId(10L);

        consumer.consumeAccountTransfer(entity);

        ArgumentCaptor<AccountTransferDto> captor = ArgumentCaptor.forClass(AccountTransferDto.class);
        verify(accountTransferService, times(1)).create(captor.capture());

        AccountTransferDto dto = captor.getValue();

        assertEquals(123L, dto.getAccountNumber());
        assertEquals(BigDecimal.valueOf(1000), dto.getAmount());
        assertEquals("Payment", dto.getPurpose());
        assertEquals(10L, dto.getAccountDetailsId());



    }

    @Test
    void consumeAccountTransfer_shouldNotCallService() {
        AccountTransfer entity = new AccountTransfer();
        entity.setAccountNumber(123L);

        doThrow(new RuntimeException("Error test"))
                .when(accountTransferService)
                .create(any());

        assertDoesNotThrow(() -> consumer.consumeAccountTransfer(entity));

        verify(accountTransferService, times(1)).create(any());
    }
}

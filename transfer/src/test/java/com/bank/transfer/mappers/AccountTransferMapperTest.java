package com.bank.transfer.mappers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.AccountTransferMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
public class AccountTransferMapperTest {
    private AccountTransferMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new AccountTransferMapperImpl();
    }

    @Test
    void toEntity_shouldMapAllFieldsCorrectly() {
        AccountTransferDto dto = AccountTransferDto.builder()
                .id(1L)
                .accountNumber(123456789L)
                .amount(new BigDecimal("500.75"))
                .purpose("Payment for services")
                .accountDetailsId(99L)
                .build();

        AccountTransfer entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getId(), entity.getId());
        assertEquals(dto.getAccountNumber(), entity.getAccountNumber());
        assertEquals(dto.getAmount(), entity.getAmount());
        assertEquals(dto.getPurpose(), entity.getPurpose());
        assertEquals(dto.getAccountDetailsId(), entity.getAccountDetailsId());

    }
    @Test
    void toEntity_shouldReturnNullWhenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    void toDto_shouldMapAllFieldsCorrectly() {
        AccountTransfer entity = new AccountTransfer();
        entity.setId(1L);
        entity.setAccountNumber(123456789L);
        entity.setAmount(new BigDecimal("500.75"));
        entity.setPurpose("Payment for services");
        entity.setAccountDetailsId(99L);

        AccountTransferDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getAccountNumber(), dto.getAccountNumber());
        assertEquals(entity.getAmount(), dto.getAmount());
        assertEquals(entity.getPurpose(), dto.getPurpose());
        assertEquals(entity.getAccountDetailsId(), dto.getAccountDetailsId());

    }

    @Test
    void toDto_shouldReturnNullWhenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    void testBidirectionalMapping() {

        AccountTransferDto dto = AccountTransferDto.builder()
                .id(1L)
                .accountNumber(123456789L)
                .amount(new BigDecimal("500.75"))
                .purpose("Payment for services")
                .accountDetailsId(99L)
                .build();

        AccountTransfer entity = mapper.toEntity(dto);
        AccountTransferDto actual = mapper.toDto(entity);

        assertEquals(dto.getId(), actual.getId());
        assertEquals(dto.getAccountNumber(), actual.getAccountNumber());
        assertEquals(dto.getAmount(), actual.getAmount());
        assertEquals(dto.getPurpose(), actual.getPurpose());
        assertEquals(dto.getAccountDetailsId(), actual.getAccountDetailsId());


    }
}

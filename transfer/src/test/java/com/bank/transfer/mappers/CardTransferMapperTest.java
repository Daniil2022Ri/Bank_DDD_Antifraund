package com.bank.transfer.mappers;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.CardTransferMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
public class CardTransferMapperTest {
    private CardTransferMapper cardTransferMapper;

    @BeforeEach
    void setUp() {
        cardTransferMapper = new CardTransferMapperImpl();
    }

    @Test
    void toEntity_shouldMapAllFieldsCorrectly() {
        CardTransferDto transferDto = CardTransferDto.builder()
                .id(1L)
                .cardNumber(123456789L)
                .amount(new BigDecimal("500.75"))
                .purpose("Payment for services")
                .accountDetailsId(99L)
                .build();

        CardTransfer entity = cardTransferMapper.toEntity(transferDto);
        assertNotNull(entity);
        assertEquals(transferDto.getId(), entity.getId());
        assertEquals(transferDto.getCardNumber(), entity.getCardNumber());
        assertEquals(transferDto.getAmount(), entity.getAmount());
        assertEquals(transferDto.getPurpose(), entity.getPurpose());
        assertEquals(transferDto.getAccountDetailsId(), entity.getAccountDetailsId());

    }
    @Test
    void toEntity_shouldReturnNullWhenDtoIsNull() {
        assertNull(cardTransferMapper.toEntity(null));
    }

    @Test
    void toDto_shouldMapAllFieldsCorrectly() {
        CardTransfer entity = new CardTransfer();
        entity.setId(1L);
        entity.setCardNumber(123456789L);
        entity.setAmount(new BigDecimal("500.75"));
        entity.setPurpose("Payment for services");
        entity.setAccountDetailsId(99L);

        CardTransferDto dto = cardTransferMapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getCardNumber(), dto.getCardNumber());
        assertEquals(entity.getAmount(), dto.getAmount());
        assertEquals(entity.getPurpose(), dto.getPurpose());
        assertEquals(entity.getAccountDetailsId(), dto.getAccountDetailsId());

    }

    @Test
    void toDto_shouldReturnNullWhenEntityIsNull() {
        assertNull(cardTransferMapper.toDto(null));
    }

    @Test
    void testBidirectionalMapping() {
    CardTransferDto dto = CardTransferDto.builder().id(1L)
            .cardNumber(123456789L)
            .amount(new BigDecimal("500.75"))
            .purpose("Payment for services")
            .accountDetailsId(99L)
            .build();

    CardTransfer entity = cardTransferMapper.toEntity(dto);
    CardTransferDto actual = cardTransferMapper.toDto(entity);

    assertNotNull(actual);
    assertEquals(dto.getId(), actual.getId());
    assertEquals(dto.getCardNumber(), actual.getCardNumber());
    assertEquals(dto.getAmount(), actual.getAmount());
    assertEquals(dto.getPurpose(), actual.getPurpose());
    assertEquals(dto.getAccountDetailsId(), actual.getAccountDetailsId());

    }

}

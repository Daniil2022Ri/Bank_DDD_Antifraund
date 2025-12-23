package com.bank.transfer.mappers;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.mapper.AccountTransferMapperImpl;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
public class PhoneTransferMapperTest {
    private PhoneTransferMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new PhoneTransferMapperImpl();
    }

    @Test
    void toEntity_shouldMapAllFieldsCorrectly() {
        PhoneTransferDto transferDto = PhoneTransferDto.builder()
                .id(1L)
                .phoneNumber(123456789L)
                .amount(new BigDecimal("500.75"))
                .purpose("Payment for services")
                .accountDetailsId(99L)
                .build();

        PhoneTransfer transfer = mapper.toEntity(transferDto);

        assertNotNull(transfer);
        assertEquals(transferDto.getId(), transfer.getId());
        assertEquals(transferDto.getPhoneNumber(), transfer.getPhoneNumber());
        assertEquals(transferDto.getAmount(), transfer.getAmount());
        assertEquals(transferDto.getPurpose(), transfer.getPurpose());
        assertEquals(transferDto.getAccountDetailsId(), transfer.getAccountDetailsId());


    }

    @Test
    void toEntity_shouldReturnNullWhenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    void toDto_shouldMapAllFieldsCorrectly() {
        PhoneTransfer entity = new PhoneTransfer();
        entity.setId(1L);
        entity.setPhoneNumber(123456789L);
        entity.setAmount(new BigDecimal("500.75"));
        entity.setPurpose("Payment for services");
        entity.setAccountDetailsId(99L);

        PhoneTransferDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getPhoneNumber(), dto.getPhoneNumber());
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
        PhoneTransferDto dto = PhoneTransferDto.builder()
                .id(1L)
                .phoneNumber(123456789L)
                .amount(new BigDecimal("500.75"))
                .purpose("Payment for services")
                .accountDetailsId(99L)
                .build();

        PhoneTransfer entity = mapper.toEntity(dto);
        PhoneTransferDto actual = mapper.toDto(entity);

        assertNotNull(actual);
        assertEquals(dto.getId(), actual.getId());
        assertEquals(dto.getPhoneNumber(), actual.getPhoneNumber());
        assertEquals(dto.getAmount(), actual.getAmount());
        assertEquals(dto.getPurpose(), actual.getPurpose());
        assertEquals(dto.getAccountDetailsId(), actual.getAccountDetailsId());





    }


}

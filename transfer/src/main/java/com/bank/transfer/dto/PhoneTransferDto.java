package com.bank.transfer.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneTransferDto {
    private Long id;
    private Long phoneNumber;
    private BigDecimal amount;
    private String purpose;
    private Long accountDetailsId;
}

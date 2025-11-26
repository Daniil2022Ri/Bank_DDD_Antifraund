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
public class CardTransferDto {
    private Long id;
    private Long cardNumber;
    private BigDecimal amount;
    private String purpose;
    private Long accountDetailsId;

}

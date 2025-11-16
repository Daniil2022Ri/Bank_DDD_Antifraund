package com.bank.transfer.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountTransferDto {
    private Long id;
    private Long accountNumber;
    private BigDecimal amount;
    private String purpose;
    private Long accountDetailsId;

}

package com.bank.account.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

//DTO для передачи данных учетной записи через API
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Учетная запись (счет)")
public class AccountDto {
    @Schema(description = "ID учетной записи", example = "1")
    private Long id;

    @NotNull(message = "Account number cannot be null")
    @Schema(description = "Номер счета", example = "123456789", required = true)
    private Integer accountNumber;

    @NotNull(message = "Bank details ID cannot be null")
    @Schema(description = "ID банковских реквизитов", example = "1001", required = true)
    private Integer bankDetailsId;

    @PositiveOrZero(message = "Money amount cannot be negative")
    @Schema(description = "Сумма денег на счете", example = "1500.50")
    private BigDecimal money;

    @Schema(description = "Разрешен ли отрицательный баланс", example = "false")
    private Boolean negativeBalance;

    @NotNull(message = "Passport ID cannot be null")
    @Schema(description = "ID паспорта", example = "5001", required = true)
    private Integer passportId;

    @NotNull(message = "Profile ID cannot be null")
    @Schema(description = "ID профиля", example = "3001", required = true)
    private Integer profileId;
}

package com.bank.account.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

//Сущность учетной записи (счета)
@Entity
@Table(name = "account_details", schema = "account")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", unique = true, nullable = false)
    @NotNull(message = "Account number cannot be null")
    private Integer accountNumber;

    @Column(name = "bank_details_id", unique = true, nullable = false)
    @NotNull(message = "Bank details ID cannot be null")
    private Integer bankDetailsId;

    @Column(name = "money", precision = 15, scale = 2)
    @PositiveOrZero(message = "Money amount cannot be negative")
    private BigDecimal money;

    @Column(name = "negative_balance")
    private Boolean negativeBalance;

    @Column(name = "passport_id", nullable = false)
    @NotNull(message = "Passport ID cannot be null")
    private Integer passportId;

    @Column(name = "profile_id", nullable = false)
    @NotNull(message = "Profile ID cannot be null")
    private Integer profileId;
}

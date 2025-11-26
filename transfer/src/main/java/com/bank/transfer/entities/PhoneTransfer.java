package com.bank.transfer.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import java.math.BigDecimal;


@Entity
@Table(name = "phone_transfer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneTransfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("phone_number")
    @Column(name = "phone_number", nullable = false)
    private Long phoneNumber;

    @JsonProperty("amount")
    @Column(name = "amount", nullable = false, precision = 20, scale = 2)
    private BigDecimal amount;

    @JsonProperty("purpose")
    @Column(name = "purpose")
    private String purpose;

    @JsonProperty("account_details_id")
    @Column(name = "account_details_id", nullable = false)
    private Long accountDetailsId;

}


package com.bank.transfer.repository;

import com.bank.transfer.entities.CardTransfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardTransferRepository extends JpaRepository<CardTransfer, Long> {
}

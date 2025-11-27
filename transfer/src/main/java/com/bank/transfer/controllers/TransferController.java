package com.bank.transfer.controllers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.services.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
@RequiredArgsConstructor
public class TransferController {
    private final TransferService transferService;

    @PostMapping("/account")
    public ResponseEntity<AccountTransferDto> transferByAccount(@RequestBody AccountTransferDto dto) {
        return ResponseEntity.ok(transferService.transferByAccount(dto));
    }


    @PostMapping("/card")
    public ResponseEntity<CardTransferDto> transferByCard(@RequestBody CardTransferDto dto) {
        return ResponseEntity.ok(transferService.transferByCard(dto));
    }


    @PostMapping("/phone")
    public ResponseEntity<PhoneTransferDto> transferByPhone(@RequestBody PhoneTransferDto dto) {
        return ResponseEntity.ok(transferService.transferByPhone(dto));
    }
}

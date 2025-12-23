package com.bank.transfer.controllers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.services.AccountTransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/account-transfers")
@RequiredArgsConstructor
public class AccountTransferController {
    private final AccountTransferService accountTransferService;

    @GetMapping
    public ResponseEntity<List<AccountTransferDto>> getAll() {
        return ResponseEntity.ok(accountTransferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountTransferDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(accountTransferService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AccountTransferDto> create(@RequestBody @Valid AccountTransferDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountTransferService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountTransferDto> update(@PathVariable Long id, @RequestBody @Valid AccountTransferDto dto) {

        return ResponseEntity.ok(accountTransferService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        accountTransferService.delete(id);
        return ResponseEntity.noContent().build();
    }

}

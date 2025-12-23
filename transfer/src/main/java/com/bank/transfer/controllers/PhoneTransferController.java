package com.bank.transfer.controllers;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.services.PhoneTransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/phone-transfers")
@RequiredArgsConstructor
public class PhoneTransferController {
    private final PhoneTransferService phoneTransferService;

    @GetMapping
    public ResponseEntity<List<PhoneTransferDto>> getAll() {
        return ResponseEntity.ok(phoneTransferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhoneTransferDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(phoneTransferService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PhoneTransferDto> create(@RequestBody @Valid PhoneTransferDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(phoneTransferService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhoneTransferDto> update(
            @PathVariable Long id, @RequestBody @Valid PhoneTransferDto dto) {

        return ResponseEntity.ok(phoneTransferService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        phoneTransferService.delete(id);
        return ResponseEntity.noContent().build();
    }



}

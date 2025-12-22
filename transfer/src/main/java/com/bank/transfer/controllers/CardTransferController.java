package com.bank.transfer.controllers;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.services.CardTransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/card-transfers")
@RequiredArgsConstructor
public class CardTransferController {
    private final CardTransferService cardTransferService;

    @GetMapping
    public ResponseEntity<List<CardTransferDto>> getAll() {
        return ResponseEntity.ok(cardTransferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardTransferDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(cardTransferService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CardTransferDto> create(@RequestBody @Valid CardTransferDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cardTransferService.create(dto));
    }


    @PutMapping("/{id}")
    public ResponseEntity<CardTransferDto> update(
            @PathVariable Long id,
            @RequestBody @Valid CardTransferDto dto) {

        return ResponseEntity.ok(cardTransferService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cardTransferService.delete(id);
        return ResponseEntity.noContent().build();
    }

}

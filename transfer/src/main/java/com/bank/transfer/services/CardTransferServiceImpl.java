package com.bank.transfer.services;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.exception.NotFoundException;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.repositories.CardTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CardTransferServiceImpl implements CardTransferService {
    private final CardTransferRepository cardTransferRepository;
    private final CardTransferMapper mapper;


    @Override
    @Transactional
    @Auditable(entityType = "CardTransfer", operation = "CREATE")
    public CardTransferDto create(CardTransferDto dto) {
        CardTransfer entity = mapper.toEntity(dto);
        CardTransfer saved = cardTransferRepository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    @Auditable(entityType = "CardTransfer", operation = "UPDATE")
    public CardTransferDto update(Long id, CardTransferDto dto) {
        CardTransfer existing = cardTransferRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Перевод по карте МИР не выполнен"));

        dto.setId(id);
        CardTransfer updated = mapper.toEntity(dto);
        CardTransfer saved = cardTransferRepository.save(updated);

        return mapper.toDto(saved);
    }

    @Override
    public CardTransferDto findById(Long id) {
        return cardTransferRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("Перевод по карте МИР не выполнен"));
    }

    @Override
    public List<CardTransferDto> findAll() {
        return cardTransferRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());


    }

    @Override
    public void delete(Long id) {
        if (!cardTransferRepository.existsById(id)) {
            throw new NotFoundException("Перевод по карте МИР не выполнен");
        }

        cardTransferRepository.deleteById(id);
    }
}

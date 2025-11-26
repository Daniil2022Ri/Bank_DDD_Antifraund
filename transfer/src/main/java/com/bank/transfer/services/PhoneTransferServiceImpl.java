package com.bank.transfer.services;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.exception.NotFoundException;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.repositories.PhoneTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PhoneTransferServiceImpl implements PhoneTransferService {
    private final PhoneTransferRepository phoneRepo;
    private final PhoneTransferMapper mapper;


    @Override
    @Transactional
    @Auditable(entityType = "PhoneTransfer", operation = "CREATE")
    public PhoneTransferDto create(PhoneTransferDto dto) {
        PhoneTransfer entity = mapper.toEntity(dto);
        PhoneTransfer saved = phoneRepo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    @Auditable(entityType = "PhoneTransfer", operation = "UPDATE")
    public PhoneTransferDto update(Long id, PhoneTransferDto dto) {
        PhoneTransfer existing = phoneRepo.findById(id).orElseThrow(() -> new NotFoundException("Перевод по номеру вашего телефона не выполнен"));

        dto.setId(id);

        PhoneTransfer updated = mapper.toEntity(dto);
        PhoneTransfer saved = phoneRepo.save(updated);
        return mapper.toDto(saved);
    }


    @Override
    public PhoneTransferDto findById(Long id) {
        return phoneRepo.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("Перевод по номеру вашего телефона не выполнен"));
    }

    public List<PhoneTransferDto> findAll() {
        return phoneRepo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public void delete(Long id) {
        if (!phoneRepo.existsById(id)) {
            throw new NotFoundException("Перевод по номеру вашего телефона не выполнен");
        }
        phoneRepo.deleteById(id);
    }



}

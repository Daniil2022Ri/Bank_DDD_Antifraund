package com.bank.transfer.services;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.repositories.AccountTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.bank.transfer.exception.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountTransferServiceImpl implements AccountTransferService {
    private final AccountTransferRepository accountRepo;
    private final AccountTransferMapper mapper;

    @Override
    @Transactional
    @Auditable(entityType = "AccountTransfer", operation = "CREATE")
    public AccountTransferDto create(AccountTransferDto dto) {
        AccountTransfer entity = mapper.toEntity(dto);
        AccountTransfer savedEntity = accountRepo.save(entity);
        return mapper.toDto(savedEntity);
    }

    @Override
    @Transactional
    @Auditable(entityType = "AccountTransfer", operation = "UPDATE")
    public AccountTransferDto update(Long id, AccountTransferDto dto) {
        AccountTransfer accountTransfer = accountRepo.findById(id)
                .orElseThrow(()-> new NotFoundException("Перевод по счёту не выполнен"));
        dto.setId(id);

        AccountTransfer updatedEntity = mapper.toEntity(dto);
        AccountTransfer savedEntity = accountRepo.save(updatedEntity);
        return mapper.toDto(savedEntity);

    }

    @Override
    public AccountTransferDto findById(Long id) {
        return accountRepo.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("Перевод по счёту не выполнен"));
    }

    @Override
    public List<AccountTransferDto> findAll() {
        return accountRepo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!accountRepo.existsById(id)) {
            throw new NotFoundException("Перевод по счёту не выполнен");
        }
        accountRepo.deleteById(id);
    }


}

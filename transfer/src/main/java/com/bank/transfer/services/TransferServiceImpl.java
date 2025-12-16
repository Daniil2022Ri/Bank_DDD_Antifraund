package com.bank.transfer.services;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.mapper.TransferMapper;
import com.bank.transfer.repositories.AccountTransferRepository;
import com.bank.transfer.repositories.CardTransferRepository;
import com.bank.transfer.repositories.PhoneTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {
    private final AccountTransferRepository accountRepo;
    private final CardTransferRepository cardRepo;
    private final PhoneTransferRepository phoneRepo;
    private final TransferMapper mapper;


    @Override
    @Transactional
    @Auditable(entityType = "AccountTransfer", operation = "CREATE")
    public AccountTransferDto transferByAccount(AccountTransferDto dto) {
        AccountTransfer entity = mapper.toEntity(dto);
        AccountTransfer saved = accountRepo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    @Auditable(entityType = "CardTransfer", operation = "CREATE")
    public CardTransferDto transferByCard(CardTransferDto dto) {
        CardTransfer entity = mapper.toEntity(dto);
        CardTransfer saved = cardRepo.save(entity);
        return mapper.toDto(saved);
    }


    @Override
    @Transactional
    @Auditable(entityType = "PhoneTransfer", operation = "CREATE")
    public PhoneTransferDto transferByPhone(PhoneTransferDto dto) {
        PhoneTransfer entity = mapper.toEntity(dto);
        PhoneTransfer saved = phoneRepo.save(entity);
        return mapper.toDto(saved);
    }
}

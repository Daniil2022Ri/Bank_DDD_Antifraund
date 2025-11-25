package service;

import config.ApplicationConstant;
import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mappers.SuspiciousTransferMapper;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.SuspiciousAccountTransferRepository;
import repository.SuspiciousCardTransferRepository;
import repository.SuspiciousPhoneTransferRepository;

import java.util.List;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class SuspiciousTransferServiceImpl implements SuspiciousTransferService {

    private final SuspiciousCardTransferRepository cardRepo;
    private final SuspiciousPhoneTransferRepository phoneRepo;
    private final SuspiciousAccountTransferRepository accountRepo;
    private final SuspiciousTransferMapper mapper;

    @Override
    public SuspiciousCardTransferDto createCard(SuspiciousCardTransferDto dto) {
        log.info("Запрос на создание карты");
        SuspiciousCardTransfer entity = mapper.toCardEntity(dto);
        SuspiciousCardTransfer saved = cardRepo.save(entity);
        return mapper.toCardDto(saved);
    }

    @Override
    public SuspiciousPhoneTransferDto createPhone(SuspiciousPhoneTransferDto dto) {
        log.info("Запрос на создание телефона");
        SuspiciousPhoneTransfer entity = mapper.toPhoneEntity(dto);
        return mapper.toPhoneDto(phoneRepo.save(entity));
    }

    @Override
    public SuspiciousAccountTransferDto createAccount(SuspiciousAccountTransferDto dto) {
        log.info("Запрос на создание аккаунта");
        SuspiciousAccountTransfer entity = mapper.toAccountEntity(dto);
        return mapper.toAccountDto(accountRepo.save(entity));
    }

    @Override
    public SuspiciousCardTransferDto updateCard(Long id, SuspiciousCardTransferDto dto) {
        SuspiciousCardTransfer entity = cardRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_CARD_NOT_FOUND, id)));

        entity.setBlocked(dto.isBlocked());
        entity.setSuspicious(dto.isSuspicious());
        entity.setBlockedReason(dto.getBlockedReason());
        entity.setSuspiciousReason(dto.getSuspiciousReason());

        return mapper.toCardDto(cardRepo.save(entity));
    }

    @Override
    public SuspiciousPhoneTransferDto updatePhone(Long id, SuspiciousPhoneTransferDto dto) {
        SuspiciousPhoneTransfer entity = phoneRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_PHONE_NOT_FOUND, id)));

        entity.setBlocked(dto.isBlocked());
        entity.setSuspicious(dto.isSuspicious());
        entity.setBlockedReason(dto.getBlockedReason());
        entity.setSuspiciousReason(dto.getSuspiciousReason());

        return mapper.toPhoneDto(phoneRepo.save(entity));
    }

    @Override
    public SuspiciousAccountTransferDto updateAccount(Long id, SuspiciousAccountTransferDto dto) {
        SuspiciousAccountTransfer entity = accountRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_ACCOUNT_NOT_FOUND, id)));

        entity.setBlocked(dto.isBlocked());
        entity.setSuspicious(dto.isSuspicious());
        entity.setBlockedReason(dto.getBlockedReason());
        entity.setSuspiciousReason(dto.getSuspiciousReason());

        return mapper.toAccountDto(accountRepo.save(entity));
    }

    @Override
    public void deleteSuspiciousTransfer(Long id, String type) {
        switch (type.toLowerCase()) {
            case ApplicationConstant.TYPE_CARD -> cardRepo.deleteById(id);
            case ApplicationConstant.TYPE_PHONE -> phoneRepo.deleteById(id);
            case ApplicationConstant.TYPE_ACCOUNT -> accountRepo.deleteById(id);
            default -> throw new IllegalArgumentException(ApplicationConstant.ERR_INVALID_TYPE + type);
        }
    }

    @Override
    public List<SuspiciousCardTransferDto> getAllCards() {
        return cardRepo.findAll().stream().map(mapper::toCardDto).toList();
    }

    @Override
    public List<SuspiciousPhoneTransferDto> getAllPhones() {
        return phoneRepo.findAll().stream().map(mapper::toPhoneDto).toList();
    }

    @Override
    public List<SuspiciousAccountTransferDto> getAllAccounts() {
        return accountRepo.findAll().stream().map(mapper::toAccountDto).toList();
    }

    @Override
    public SuspiciousCardTransferDto getCardById(Long id) {
        return mapper.toCardDto(cardRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_CARD_NOT_FOUND, id))));
    }

    @Override
    public SuspiciousPhoneTransferDto getPhoneById(Long id) {
        return mapper.toPhoneDto(phoneRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_PHONE_NOT_FOUND, id))));
    }

    @Override
    public SuspiciousAccountTransferDto getAccountById(Long id) {
        return mapper.toAccountDto(accountRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format(ApplicationConstant.ERR_NOT_FOUND_TEMPLATE, ApplicationConstant.ERR_ACCOUNT_NOT_FOUND, id))));
    }

    @Override
    public List<?> getAll(String type) {
        return switch (type.toLowerCase()) {
            case ApplicationConstant.TYPE_CARD -> getAllCards();
            case ApplicationConstant.TYPE_PHONE -> getAllPhones();
            case ApplicationConstant.TYPE_ACCOUNT -> getAllAccounts();
            default -> throw new IllegalArgumentException(ApplicationConstant.ERR_INVALID_TYPE + type);
        };
    }

    @Override
    public Object getById(Long id, String type) {
        return switch (type.toLowerCase()) {
            case ApplicationConstant.TYPE_CARD -> getCardById(id);
            case ApplicationConstant.TYPE_PHONE -> getPhoneById(id);
            case ApplicationConstant.TYPE_ACCOUNT -> getAccountById(id);
            default -> throw new IllegalArgumentException(ApplicationConstant.ERR_INVALID_TYPE + type);
        };
    }
}
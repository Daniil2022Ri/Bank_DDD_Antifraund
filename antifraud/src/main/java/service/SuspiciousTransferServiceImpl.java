package service;

import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import lombok.AllArgsConstructor;
import mapers.SuspiciousTransferMapper;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.SuspiciousAccountTransferRepository;
import repository.SuspiciousCardTransferRepository;
import repository.SuspiciousPhoneTransferRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class SuspiciousTransferServiceImpl implements SuspiciousTransferService{

    @Autowired
    private final SuspiciousCardTransferRepository transferCardRepository;

    @Autowired
    private final SuspiciousPhoneTransferRepository transferPhoneRepository;

    @Autowired
    private final SuspiciousAccountTransferRepository transferAccountRepository;

    @Autowired
    private final AuditService auditService;

    @Autowired
    private final SuspiciousTransferMapper transferMapper;

    //======================= validate suspicion (Account, Card, Phone) ===============
    @Override
    public SuspiciousAccountTransferDto validateAccountTransfer(String fromAccount, String toAccount, BigDecimal amount) {

        SuspiciousAccountTransfer AccountTransfer = new SuspiciousAccountTransfer();
        boolean isSuspicious = chekAccountSuspicious(fromAccount , toAccount, amount);
        boolean isBlocked = checkAccountBlocked(fromAccount, toAccount);
        AccountTransfer.setSuspicious(isSuspicious);
        AccountTransfer.setBloked(isBlocked);
        AccountTransfer.setSuspiciousReason(isSuspicious ? "Перевод крупной суммы между обычным счетом" : null);
        AccountTransfer.setBlokedReason(isBlocked ? "Блокировка аккаунта" :null);
        SuspiciousAccountTransfer save = transferAccountRepository.save(AccountTransfer);
        auditService.logAccountTransferValidation(fromAccount , toAccount , amount , save);
        return transferMapper.mappingToDtoSuspiciousAccount(save);
    }

    @Override
    public SuspiciousCardTransferDto validateCardTransfer(String fromCard, String toCard, BigDecimal amount) {
        SuspiciousCardTransfer CardTransfer = new SuspiciousCardTransfer();
        boolean isSuspicious = chekCardSuspicious(fromCard , toCard , amount);
        boolean isBlocked = checkCardBloked(fromCard);
        CardTransfer.setSuspicious(isSuspicious);
        CardTransfer.setCardBlocked(isBlocked);
        CardTransfer.setSuspiciousReason(isSuspicious ? "Подозрительная транзакция карты" : null);
        CardTransfer.setBlockedReason(isBlocked ? "Карта заблокирована" : null);
        SuspiciousCardTransfer save = transferCardRepository.save(CardTransfer);
        auditService.logCardTransferValidation(fromCard, toCard, amount, save);
        return mapCardToDto(save);
    }

    @Override
    public SuspiciousPhoneTransferDto validatePhoneTransfer(String fromPhone, String toPhone, BigDecimal amount) {
        SuspiciousPhoneTransfer PhoneTransfer = new SuspiciousPhoneTransfer();
        boolean isSuspicious = checkPhoneSuspicious(fromPhone , toPhone , amount);
        boolean isBlocked = checkPhoneBlocked(toPhone);
        PhoneTransfer.setSuspicious(isSuspicious);
        PhoneTransfer.setBlocked(isBlocked);
        PhoneTransfer.setSuspiciousReason(isSuspicious ? "Подозрительная активность Телефона" : null);
        PhoneTransfer.setBlockedReason(isBlocked ? "Телефон заблокирован" : null);
        SuspiciousPhoneTransfer save = transferPhoneRepository.save(PhoneTransfer);
        auditService.logPhoneTransferValidation(fromPhone, toPhone , amount , save);
        return transferMapper.mappingToDtoSuspiciousPhone(save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SuspiciousAccountTransferDto> getSuspiciousAccountTransfers() {
        return transferAccountRepository.findBySuspiciousTrueOrBlockedTrue()
                .stream().map(transferMapper::mappingToDtoSuspiciousAccount)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SuspiciousCardTransferDto> getSuspiciousCardTransfers() {
        return transferCardRepository.findBySuspiciousTrueOrCardBlockedTrue()
                .stream().map(this::mapCardToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SuspiciousPhoneTransferDto> getSuspiciousPhoneTransfers() {
        return transferPhoneRepository.findBySuspiciousTrueOrBlockedTrue()
                .stream().map(transferMapper::mappingToDtoSuspiciousPhone)
                .collect(Collectors.toList());
    }

    //=================================== Transfer ====================
    @Override
    public boolean unblockTransfer(String transferType, int transferId) {
        boolean result = switch (transferType.toLowerCase()){
            case "account" -> unblockAccountTransfer(transferId);
            case "card" -> unblockCardTransfer(transferId);
            case "phone" -> unblockPhoneTransfer(transferId);
            default -> false;
        };
        if(result){
            auditService.logUnblockOperation(transferType , transferId);
        }
        return result;
    }


    //================= Method chekSuspiciounsTransactions ================
    private boolean chekAccountSuspicious(String fromAccount , String toAccount, BigDecimal amount){
        return amount.compareTo(new BigDecimal("10000")) > 0;
    }

    private boolean checkAccountBlocked(String fromAccount, String toAccount){
        return fromAccount.startsWith("999") || toAccount.startsWith("999");
    }

    private boolean chekCardSuspicious(String fromCard, String toCard, BigDecimal amount){
        return amount.compareTo(new BigDecimal("50000")) > 0;
    }
    private boolean checkCardBloked(String fromCard){
        return fromCard.endsWith("0000");
    }
    private boolean checkPhoneSuspicious(String fromPhone, String toPhone, BigDecimal amount) {
        return amount.compareTo(new BigDecimal("10000")) > 0;
    }
    private boolean checkPhoneBlocked(String toPhone) {
        return toPhone.equals("79990000000");
    }
    //============== Method Unblock ================
    private boolean unblockAccountTransfer(long transferId){
        return transferAccountRepository.findById(transferId)
            .map(transfer -> {
            transfer.setBloked(false);
            transfer.setBlokedReason("Разблокировка Аккаунта");
            transferAccountRepository.save(transfer);
            return true;
        })
                .orElse(false);
    }
    private boolean unblockCardTransfer(long transferId) {
        return transferCardRepository.findById(transferId)
                .map(transfer -> {
                    transfer.setCardBlocked(false);
                    transfer.setBlockedReason("Разблокировка Карты");
                    transferCardRepository.save(transfer);
                    return true;
                })
                .orElse(false);
    }

    private boolean unblockPhoneTransfer(long transferId) {
        return transferPhoneRepository.findById(transferId)
                .map(transfer -> {
                    transfer.setBlocked(false);
                    transfer.setBlockedReason("Разблокировка Телефона");
                    transferPhoneRepository.save(transfer);
                    return true;
                })
                .orElse(false);
    }

    //=========== Action Transfer (Card,Phone,Account) ============


    //=========== Mapping Card ============
    private SuspiciousCardTransferDto mapCardToDto(SuspiciousCardTransfer entity) {
        SuspiciousCardTransferDto dto = new SuspiciousCardTransferDto();
        dto.setId(entity.getId());
        dto.setBlocked(entity.isCardBlocked());
        dto.setSuspicious(entity.isSuspicious());
        dto.setBlockedReason(entity.getBlockedReason());
        dto.setSuspiciousReason(entity.getSuspiciousReason());
        return dto;
    }
}

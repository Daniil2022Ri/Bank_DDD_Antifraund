package service;

import dto.AuditDto;
import lombok.AllArgsConstructor;
import mapers.AuditMapper;
import mapers.SuspiciousTransferMapper;
import model.Audit;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.AuditRepository;
import repository.SuspiciousAccountTransferRepository;


import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuditServiceImpl implements AuditService {

    @Autowired
    private final SuspiciousAccountTransferRepository accountTransferRepository;
    @Autowired
    private final AuditMapper auditMapper;
    @Autowired
    private final SuspiciousTransferMapper suspiciousTransferMapper;
    @Autowired
    private final AuditRepository auditRepository;


    @Override
    public void logAccountTransferValidation(String fromAccount, String toAccount, BigDecimal amount,
                                             SuspiciousAccountTransfer result) {

        Audit audit = new Audit();
        audit.setEntityType("ACCOUNT_TRANSFER");
        audit.setOperationType("VALIDATION");
        audit.setCreatedBy("ANTI_FRAUD_SYSTEM");
        audit.setCreatedAt(LocalTime.now());

        String newEntityJson = String.format(
                "{\"id\": %d, \"suspicious\": %s, \"blocked\": %s, \"suspiciousReason\": \"%s\", \"blockedReason\": \"%s\"}",
                result.getId(),
                result.isSuspicious(),
                result.isBloked(),
                result.getSuspiciousReason(),
                result.getBlokedReason()
        );

        String entityJson = String.format(
                "{\"fromAccount\": \"%s\", \"toAccount\": \"%s\", \"amount\": %s}",
                fromAccount,
                toAccount,
                amount.toString()
        );

        audit.setNewEntityJson(newEntityJson);
        audit.setEntityJson(entityJson);

        auditRepository.save(audit);
    }

    @Override
    public void logCardTransferValidation(String fromCard, String toCard, BigDecimal amount,
                                          SuspiciousCardTransfer result) {

        Audit audit = new Audit();
        audit.setEntityType("CARD_TRANSFER");
        audit.setOperationType("VALIDATION");
        audit.setCreatedBy("ANTI_FRAUD_SYSTEM");
        audit.setCreatedAt(LocalTime.now());

        String newEntityJson = String.format(
                "{\"id\": %d, \"suspicious\": %s, \"cardBlocked\": %s, \"suspiciousReason\": \"%s\", \"blockedReason\": \"%s\"}",
                result.getId(),
                result.isSuspicious(),
                result.isCardBlocked(),
                result.getSuspiciousReason(),
                result.getBlockedReason()
        );

        String entityJson = String.format(
                "{\"fromCard\": \"%s\", \"toCard\": \"%s\", \"amount\": %s}",
                fromCard,
                toCard,
                amount.toString()
        );

        audit.setNewEntityJson(newEntityJson);
        audit.setEntityJson(entityJson);

        auditRepository.save(audit);
    }

    @Override
    public void logPhoneTransferValidation(String fromPhone, String toPhone, BigDecimal amount,
                                           SuspiciousPhoneTransfer result) {

        Audit audit = new Audit();
        audit.setEntityType("PHONE_TRANSFER");
        audit.setOperationType("VALIDATION");
        audit.setCreatedBy("ANTI_FRAUD_SYSTEM");
        audit.setCreatedAt(LocalTime.now());

        String newEntityJson = String.format(
                "{\"id\": %d, \"suspicious\": %s, \"blocked\": %s, \"suspiciousReason\": \"%s\", \"blockedReason\": \"%s\"}",
                result.getId(),
                result.isSuspicious(),
                result.isBlocked(),
                result.getSuspiciousReason(),
                result.getBlockedReason()
        );

        String entityJson = String.format(
                "{\"fromPhone\": \"%s\", \"toPhone\": \"%s\", \"amount\": %s}",
                fromPhone,
                toPhone,
                amount.toString()
        );

        audit.setNewEntityJson(newEntityJson);
        audit.setEntityJson(entityJson);

        auditRepository.save(audit);
    }

    @Override
    public void logUnblockOperation(String entityType, int transferId) {

        Audit audit = new Audit();
        audit.setEntityType(entityType.toUpperCase() + "_TRANSFER");
        audit.setOperationType("UNBLOCK");
        audit.setCreatedBy("OPERATOR");
        audit.setCreatedAt(LocalTime.now());

        String entityJson = String.format("{\"transferId\": %d}", transferId);

        audit.setEntityJson(entityJson);
        audit.setNewEntityJson("{\"action\": \"unblock\"}");

        auditRepository.save(audit);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditDto> getAllAuditRecords() {
        return auditRepository.findAll()
                .stream()
                .map(auditMapper::AuditMappingDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditDto> getAuditRecordsByOperationType(String operationType) {
        return auditRepository.findByOperationType(operationType)
                .stream()
                .map(auditMapper::AuditMappingDto)
                .collect(Collectors.toList());
    }
}

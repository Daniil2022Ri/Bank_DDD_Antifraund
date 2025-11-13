package service;

import dto.AuditDto;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;

import java.math.BigDecimal;
import java.util.List;

public interface AuditService {

    void logAccountTransferValidation(String fromAccount, String toAccount , BigDecimal amount , SuspiciousAccountTransfer accountResult);
    void logCardTransferValidation(String fromCard, String toCard, BigDecimal amount, SuspiciousCardTransfer result);
    void logPhoneTransferValidation(String fromPhone, String toPhone, BigDecimal amount, SuspiciousPhoneTransfer result);
    void logUnblockOperation(String entityType, int transferId);
    List<AuditDto> getAllAuditRecords();
    List<AuditDto> getAuditRecordsByOperationType(String operationType);

}

package service;

import dto.AuditDto;
import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
public interface SuspiciousTransferService {

    /**
     * Проверить перевод между счетами на подозрительность
     */
    SuspiciousAccountTransferDto validateAccountTransfer(String fromAccount, String toAccount, BigDecimal amount);

    /**
     * Проверить перевод по карте на подозрительность
     */
    SuspiciousCardTransferDto validateCardTransfer(String fromCard, String toCard, BigDecimal amount);

    /**
     * Проверить телефонный перевод на подозрительность
     */
    SuspiciousPhoneTransferDto validatePhoneTransfer(String fromPhone, String toPhone, BigDecimal amount);

    /**
     * Получить все подозрительные переводы между счетами
     */
    List<SuspiciousAccountTransferDto> getSuspiciousAccountTransfers();

    /**
     * Получить все подозрительные переводы по картам
     */
    List<SuspiciousCardTransferDto> getSuspiciousCardTransfers();

    /**
     * Получить все подозрительные телефонные переводы
     */
    List<SuspiciousPhoneTransferDto> getSuspiciousPhoneTransfers();

    /**
     * Разблокировать перевод по ID и типу
     */
    boolean unblockTransfer(String transferType, int transferId);
}

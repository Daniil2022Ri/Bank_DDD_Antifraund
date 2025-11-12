package dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class SuspiciousAccountTransferDto {
    private int id;
    private boolean IsBlocked;
    private boolean isSuspicious;
    private String blockedReason;
    private String suspicious_reason;
}

package dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class SuspiciousCardTransferDto {

    private int id;
    private boolean isBlocked;
    private boolean isSuspicious;
    private String blockedReason;
    private String suspiciousReason;

}

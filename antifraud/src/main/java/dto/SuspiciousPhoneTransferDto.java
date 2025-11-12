package dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class SuspiciousPhoneTransferDto {

    private int id;
    private boolean isBlocked;
    private boolean isSuspicious;
    private String blokedReason;

}

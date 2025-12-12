package Unit;

import config.TestConstants;
import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import mappers.SuspiciousTransferMapper;
import mappers.SuspiciousTransferMapperImpl;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static config.ApplicationConstant.TEST_ID;
import static config.TestConstants.ID_VALID;
import static config.TestConstants.BLOCKED_TRUE;
import static config.TestConstants.SUSPICIOUS_FALSE;
import static config.TestConstants.REASON_BLOCKED;
import static config.TestConstants.SUSPICIOUS_TRUE;
import static config.TestConstants.BLOCKED_FALSE;
import static config.TestConstants.REASON_SUSPICIOUS;
import static config.TestConstants.BLOCKED_REASON;
import static config.TestConstants.SUSPICIOUS_REASON;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(SpringExtension.class)
class SuspiciousTransferMapperTest {

    private final SuspiciousTransferMapper mapper = new SuspiciousTransferMapperImpl();



    @Test
    @DisplayName("Mapping: DTO -> Entity (Card)")
    void toCardEntity() {
        SuspiciousCardTransferDto dto = SuspiciousCardTransferDto.builder()
                .id(ID_VALID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_FALSE)
                .blockedReason(REASON_BLOCKED)
                .build();

        SuspiciousCardTransfer entity = mapper.toCardEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getId(), entity.getId());
        assertEquals(dto.isBlocked(), entity.isBlocked());
        assertEquals(dto.getBlockedReason(), entity.getBlockedReason());
    }

    @Test
    @DisplayName("Mapping: Entity -> DTO (Card)")
    void toCardDto() {
        SuspiciousCardTransfer entity = SuspiciousCardTransfer.builder()
                .id(ID_VALID)
                .blocked(BLOCKED_FALSE)
                .suspicious(SUSPICIOUS_TRUE)
                .suspiciousReason(REASON_SUSPICIOUS)
                .build();

        SuspiciousCardTransferDto dto = mapper.toCardDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.isSuspicious(), dto.isSuspicious());
        assertEquals(entity.getSuspiciousReason(), dto.getSuspiciousReason());
    }

    private SuspiciousCardTransferDto createTestCardDto() {
        return SuspiciousCardTransferDto.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

    private SuspiciousCardTransfer createTestCardEntity() {
        return SuspiciousCardTransfer.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

    private SuspiciousPhoneTransferDto createTestPhoneDto() {
        return SuspiciousPhoneTransferDto.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

    private SuspiciousPhoneTransfer createTestPhoneEntity() {
        return SuspiciousPhoneTransfer.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

    private SuspiciousAccountTransferDto createTestAccountDto() {
        return SuspiciousAccountTransferDto.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

    private SuspiciousAccountTransfer createTestAccountEntity() {
        return SuspiciousAccountTransfer.builder()
                .id(TEST_ID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(BLOCKED_REASON)
                .suspiciousReason(SUSPICIOUS_REASON)
                .build();
    }

}

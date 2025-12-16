package com.bank.transfer.services;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.entities.Audit;
import com.bank.transfer.repositories.AuditRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuditServiceImplTest {

    @Mock
    private AuditRepository auditRepository;

    @InjectMocks
    private AuditServiceImpl auditService;

    @Test
    void findAll_shouldReturnMappedDtos() {
        OffsetDateTime now = OffsetDateTime.now();
        Audit audit = Audit.builder()
                .id(1L)
                .entityType("Account")
                .operationType("CREATE")
                .createdBy("user1")
                .modifiedBy("user2")
                .createdAt(now)
                .modifiedAt(now.plusMinutes(5))
                .entityJson("{\"id\": 1, \"balance\": 1000}")
                .newEntityJson("{\"id\": 1, \"balance\": 1500}")
                .build();

        when(auditRepository.findAll()).thenReturn(List.of(audit));

        List<AuditDto> dtos = auditService.findAll();

        assertNotNull(dtos);
        assertEquals(1, dtos.size());

        AuditDto dto = dtos.get(0);
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals(audit.getEntityType(), dto.getEntityType());
        assertEquals(audit.getOperationType(), dto.getOperationType());
        assertEquals(audit.getCreatedBy(), dto.getCreatedBy());
        assertEquals(audit.getModifiedBy(), dto.getModifiedBy());
        assertEquals(audit.getCreatedAt(), dto.getCreatedAt());
        assertEquals(audit.getModifiedAt(), dto.getModifiedAt());
        assertEquals(audit.getEntityJson(), dto.getEntityJson());
        assertEquals(audit.getNewEntityJson(), dto.getNewEntityJson());

//        verify(auditRepository, times(1)).findAll();
        verify(auditRepository).findAll();
    }

    @Test
    void findAll_shouldReturnEmptyList_whenNoAuditsExist() {
        when(auditRepository.findAll()).thenReturn(List.of());
        List<AuditDto> dtos = auditService.findAll();

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
        verify(auditRepository).findAll();

    }
}

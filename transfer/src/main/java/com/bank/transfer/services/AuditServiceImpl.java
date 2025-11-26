package com.bank.transfer.services;

import com.bank.transfer.dto.AuditDto;

import java.util.List;
import java.util.stream.Collectors;

import com.bank.transfer.entities.Audit;
import com.bank.transfer.repositories.AuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {
    private final AuditRepository auditRepository;


    @Override
    public List<AuditDto> findAll() {
        return auditRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    private AuditDto toDto(Audit audit) {
        return AuditDto.builder()
                .id(audit.getId())
                .entityType(audit.getEntityType())
                .operationType(audit.getOperationType())
                .createdBy(audit.getCreatedBy())
                .modifiedBy(audit.getModifiedBy())
                .createdAt(audit.getCreatedAt())
                .modifiedAt(audit.getModifiedAt())
                .newEntityJson(audit.getNewEntityJson())
                .entityJson(audit.getEntityJson())
                .build();
    }

}


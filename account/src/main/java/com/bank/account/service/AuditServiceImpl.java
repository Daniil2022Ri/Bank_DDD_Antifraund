package com.bank.account.service;

import com.bank.account.dto.AuditDto;
import com.bank.account.entity.AuditEntity;
import com.bank.account.mapper.AuditMapper;
import com.bank.account.repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditRepository auditRepository;
    private final AuditMapper auditMapper;

    @Override
    @Transactional
    public AuditDto save(AuditDto auditDto) {
        log.info("Saving audit record for entity type: {}", auditDto.getEntityType());

        AuditEntity auditEntity = auditMapper.toEntity(auditDto);
        AuditEntity savedAudit = auditRepository.save(auditEntity);

        log.info("Audit record saved successfully. ID: {}, Operation: {}",
                savedAudit.getId(), savedAudit.getOperationType());

        return auditMapper.toDto(savedAudit);
    }
}

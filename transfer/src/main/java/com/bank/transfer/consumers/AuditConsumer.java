package com.bank.transfer.consumers;

import com.bank.transfer.entities.Audit;
import com.bank.transfer.repositories.AuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditConsumer {

    private final AuditRepository auditRepository;

    @KafkaListener(topics = "${app.kafka.topics.audit:audit-topic}")
    public void consumeAudit(Audit audit) {
        log.info("Consuming audit event: {}", audit);
        auditRepository.save(audit);
    }
}

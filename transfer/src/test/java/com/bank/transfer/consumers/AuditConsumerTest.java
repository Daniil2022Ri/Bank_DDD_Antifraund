package com.bank.transfer.consumers;

import com.bank.transfer.entities.Audit;
import com.bank.transfer.repositories.AuditRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.mock;

public class AuditConsumerTest {

    @Test
    void consumeAudit_ShouldSaveAudit() {

        AuditRepository repository = Mockito.mock(AuditRepository.class);
        AuditConsumer consumer = new AuditConsumer(repository);

        Audit audit = new Audit();
        audit.setId(1L);
        audit.setEntityType("TEST");
        audit.setOperationType("CREATE");

        consumer.consumeAudit(audit);

        Mockito.verify(repository, Mockito.times(1)).save(audit);
    }

}

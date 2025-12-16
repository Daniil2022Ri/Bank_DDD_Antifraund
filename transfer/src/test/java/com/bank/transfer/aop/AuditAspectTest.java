package com.bank.transfer.aop;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.entities.Audit;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import org.springframework.kafka.core.KafkaTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class AuditAspectTest {

    @Test
    void auditableMethodCalledAspectTriggers(){
        KafkaTemplate<String, Audit> kafkaTemplate = mock(KafkaTemplate.class);
        ObjectMapper objectMapper = new ObjectMapper();

        AuditAspect auditAspect = new AuditAspect(kafkaTemplate, objectMapper);

        TestService testService = new TestService();
        AspectJProxyFactory aspectJProxyFactory = new AspectJProxyFactory(testService);
        aspectJProxyFactory.addAspect(auditAspect);

        TestService testServiceProxy = (TestService) aspectJProxyFactory.getProxy();

        testServiceProxy.run();

        verify(kafkaTemplate, times(1)).send(any(), any());
    }

    static class TestService {
        @Auditable
        public void run(){}
    }
}

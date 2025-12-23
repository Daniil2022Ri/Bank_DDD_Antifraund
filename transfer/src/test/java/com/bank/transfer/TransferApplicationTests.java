package com.bank.transfer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        properties = {
                "spring.liquibase.enabled=false",
                "app.kafka.host=localhost:9092"
        }
)
class TransferApplicationTests {

    @Test
    void contextLoads() {
        assertTrue(true);
    }
}

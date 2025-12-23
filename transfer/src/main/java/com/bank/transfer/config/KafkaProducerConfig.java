package com.bank.transfer.config;

import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.Audit;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.retry.annotation.EnableRetry;

import java.util.HashMap;
import java.util.Map;

@Configuration
//@EnableKafka
@EnableRetry
@ConditionalOnProperty(prefix = "app", name = "kafka.enabled", havingValue = "true")
public class KafkaProducerConfig {

    @Value("${app.kafka.host}")
    private String kafkaHost;

    private Map<String, Object> baseProducerConfig() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaHost);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        return props;
    }

    @Bean
    public ProducerFactory<String, AccountTransfer> accountTransferProducerFactory() {
        Map<String, Object> props = baseProducerConfig();
        JsonSerializer<AccountTransfer> serializer = new JsonSerializer<>();
        serializer.setAddTypeInfo(false);
        return new DefaultKafkaProducerFactory<>(props, new StringSerializer(), serializer);
    }

    @Bean
    public KafkaTemplate<String, AccountTransfer> accountTransferKafkaTemplate() {
        return new KafkaTemplate<>(accountTransferProducerFactory());
    }

    @Bean
    public ProducerFactory<String, CardTransfer> cardTransferProducerFactory() {
        Map<String, Object> props = baseProducerConfig();
        JsonSerializer<CardTransfer> serializer = new JsonSerializer<>();
        serializer.setAddTypeInfo(false);
        return new DefaultKafkaProducerFactory<>(props, new StringSerializer(), serializer);
    }

    @Bean
    public KafkaTemplate<String, CardTransfer> cardTransferKafkaTemplate() {
        return new KafkaTemplate<>(cardTransferProducerFactory());
    }

    @Bean
    public ProducerFactory<String, PhoneTransfer> phoneTransferProducerFactory() {
        Map<String, Object> props = baseProducerConfig();
        JsonSerializer<PhoneTransfer> serializer = new JsonSerializer<>();
        serializer.setAddTypeInfo(false);
        return new DefaultKafkaProducerFactory<>(props, new StringSerializer(), serializer);
    }

    @Bean
    public KafkaTemplate<String, PhoneTransfer> phoneTransferKafkaTemplate() {
        return new KafkaTemplate<>(phoneTransferProducerFactory());

    }

    @Bean
    public ProducerFactory<String, Audit> auditProducerFactory() {
        Map<String, Object> props = baseProducerConfig();
        JsonSerializer<Audit> serializer = new JsonSerializer<>();
        serializer.setAddTypeInfo(false);
        return new DefaultKafkaProducerFactory<>(props, new StringSerializer(), serializer);
    }

    @Bean
    public KafkaTemplate<String, Audit> auditKafkaTemplate() {
        return new KafkaTemplate<>(auditProducerFactory());
    }
}

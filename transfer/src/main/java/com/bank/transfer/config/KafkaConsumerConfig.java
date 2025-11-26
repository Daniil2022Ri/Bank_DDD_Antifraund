package com.bank.transfer.config;

import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.retry.annotation.EnableRetry;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
@EnableRetry
@ConditionalOnProperty(prefix = "app", name = "kafka.enabled", havingValue = "true")
public class KafkaConsumerConfig {

    @Value("${app.kafka.host}")
    private String kafkaHost;

    @Value("${app.kafka.max-poll-record:1000}")
    private int maxPollRecord;

    @Value("${app.kafka.consumer-group-id:user-consumer-test}")
    private String kafkaConsumerGroupId;

    private Map<String, Object> baseConsumerConfig() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaHost);
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, maxPollRecord);
        return props;
    }

    @Bean
    public ConsumerFactory<String, AccountTransfer> accountTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaConsumerGroupId + "-account");

        JsonDeserializer<AccountTransfer> deserializer = new JsonDeserializer<>(AccountTransfer.class);
        deserializer.ignoreTypeHeaders();
        deserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(map, new StringDeserializer(), deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, AccountTransfer> accountTransferKafkaListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, AccountTransfer> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(accountTransferConsumerFactory());
        return factory;
    }

    @Bean
    public ConsumerFactory<String, CardTransfer> cardTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaConsumerGroupId + "-card");

        JsonDeserializer<CardTransfer> deserializer = new JsonDeserializer<>(CardTransfer.class);
        deserializer.ignoreTypeHeaders();
        deserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(map, new StringDeserializer(), deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, CardTransfer> cardTransferKafkaListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, CardTransfer> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(cardTransferConsumerFactory());
        return factory;
    }


    @Bean
    public ConsumerFactory<String, PhoneTransfer> phoneTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaConsumerGroupId + "-phone");

        JsonDeserializer<PhoneTransfer> deserializer = new JsonDeserializer<>(PhoneTransfer.class);
        deserializer.ignoreTypeHeaders();
        deserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(map, new StringDeserializer(),deserializer);

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, PhoneTransfer> phoneTransferKafkaListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, PhoneTransfer> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(phoneTransferConsumerFactory());
        return factory;
    }


}

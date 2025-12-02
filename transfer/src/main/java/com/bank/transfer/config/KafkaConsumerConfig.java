package com.bank.transfer.config;

import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import lombok.RequiredArgsConstructor;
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
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.retry.annotation.EnableRetry;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class KafkaConsumerConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${app.kafka.consumer-group-id:transfer-group}")
    private String baseGroupId;

    private Map<String, Object> baseConsumerConfig() {
        Map<String, Object> map = new HashMap<>();
        map.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        map.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        map.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        map.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        map.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        return map;
    }



    @Bean
    public ConsumerFactory<String, AccountTransfer> accountTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, baseGroupId + "-account");

        JsonDeserializer<AccountTransfer> deserializer = new JsonDeserializer<>(AccountTransfer.class);
        deserializer.addTrustedPackages("*");
        deserializer.ignoreTypeHeaders();

        return new DefaultKafkaConsumerFactory<>(
                map,
                new StringDeserializer(),
                deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, AccountTransfer>
    accountTransferKafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, AccountTransfer> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(accountTransferConsumerFactory());
        return factory;
    }



    @Bean
    public ConsumerFactory<String, CardTransfer> cardTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, baseGroupId + "-card");

        JsonDeserializer<CardTransfer> deserializer = new JsonDeserializer<>(CardTransfer.class);
        deserializer.addTrustedPackages("*");
        deserializer.ignoreTypeHeaders();

        return new DefaultKafkaConsumerFactory<>(
                map,
                new StringDeserializer(),
                deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, CardTransfer>
    cardTransferKafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, CardTransfer> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(cardTransferConsumerFactory());
        return factory;
    }


    @Bean
    public ConsumerFactory<String, PhoneTransfer> phoneTransferConsumerFactory() {
        Map<String, Object> map = new HashMap<>(baseConsumerConfig());
        map.put(ConsumerConfig.GROUP_ID_CONFIG, baseGroupId + "-phone");

        JsonDeserializer<PhoneTransfer> deserializer = new JsonDeserializer<>(PhoneTransfer.class);
        deserializer.addTrustedPackages("*");
        deserializer.ignoreTypeHeaders();

        return new DefaultKafkaConsumerFactory<>(
                map,
                new StringDeserializer(),
                deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, PhoneTransfer>
    phoneTransferKafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, PhoneTransfer> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(phoneTransferConsumerFactory());
        return factory;
    }


}

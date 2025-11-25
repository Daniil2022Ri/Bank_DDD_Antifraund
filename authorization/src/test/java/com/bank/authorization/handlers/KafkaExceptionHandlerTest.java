package com.bank.authorization.handlers;

import com.bank.authorization.exceptions.CustomValidException;
import com.bank.authorization.exceptions.UnknownEventException;
import com.bank.authorization.handlers.KafkaExceptionHandler;
import jakarta.persistence.EntityNotFoundException;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.errors.NetworkException;
import org.apache.kafka.common.errors.RecordDeserializationException;
import org.apache.kafka.common.errors.TimeoutException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.listener.ListenerExecutionFailedException;
import org.springframework.kafka.listener.MessageListenerContainer;

import static org.assertj.core.api.Assertions.assertThat;


@ExtendWith(MockitoExtension.class)
class KafkaExceptionHandlerTest {

    @Mock
    private Consumer<?, ?> consumer;
    @Mock
    private MessageListenerContainer listenerContainer;

    private ConsumerRecord<?, ?> record;

    @InjectMocks
    private KafkaExceptionHandler kafkaExceptionHandler;

    @BeforeEach
    void setUp() {
        record = new ConsumerRecord<>(
                "test-topic",
                0,
                0,
                "key",
                "test-value"
        );
    }

    @Test
    void handleRecordDeserializationException() {
        RecordDeserializationException exception = new RecordDeserializationException(
                new TopicPartition(record.topic(), record.partition()), record.offset(), "error", new RuntimeException("error")
        );

        boolean result = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);

        assertThat(result).isTrue();
    }

    @Test
    void handleListenerExecutionFailedException_EntityNotFoundException() {
        EntityNotFoundException cause = new EntityNotFoundException("not found");
        ListenerExecutionFailedException exception = new ListenerExecutionFailedException("error", cause);

        boolean result = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);

        assertThat(result).isTrue();
    }

    @Test
    void handleListenerExecutionFailedException_CustomValidException() {
        CustomValidException cause = new CustomValidException("valid exp");
        ListenerExecutionFailedException exception = new ListenerExecutionFailedException("error", cause);

        boolean result = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);

        assertThat(result).isTrue();
    }

    @Test
    void handleListenerExecutionFailedException_UnknownEventException() {
        UnknownEventException cause = new UnknownEventException("event error");
        ListenerExecutionFailedException exception = new ListenerExecutionFailedException("error", cause);

        boolean result = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);

        assertThat(result).isTrue();
    }

    @Test
    void handleRemainingException_TimeoutException() {
        TimeoutException exception = new TimeoutException("timeout exp");

        boolean firstResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(firstResult).isFalse();
        boolean secondResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(secondResult).isFalse();
        boolean thirdResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(thirdResult).isFalse();
        boolean lastResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(lastResult).isTrue();

    }

    @Test
    void handleRemainingException_NetworkException() {
        NetworkException exception = new NetworkException("network exp");

        boolean firstResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(firstResult).isFalse();
        boolean secondResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(secondResult).isFalse();
        boolean thirdResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(thirdResult).isFalse();
        boolean lastResult = kafkaExceptionHandler.handleOne(exception, record, consumer, listenerContainer);
        assertThat(lastResult).isTrue();

    }
}
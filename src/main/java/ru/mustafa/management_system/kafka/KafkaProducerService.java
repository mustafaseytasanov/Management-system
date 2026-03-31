package ru.mustafa.management_system.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Class KafkaProducerService.
 * @author Mustafa
 * @version 1.0.
 */
@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    /**
     * Constructor KafkaProducerService.
     * @param kafkaTemplate kafkaTemplate.
     */
    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sending kafka message.
     * @param message message.
     */
    public void sendMessage(String message) {
        kafkaTemplate.send("my_topic", message); // Отправляем сообщение в топик "my_topic"
        System.out.println("Сообщение отправлено в Kafka: " + message);
    }
}

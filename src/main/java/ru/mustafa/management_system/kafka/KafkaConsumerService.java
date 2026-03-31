package ru.mustafa.management_system.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Class KafkaConsumerService.
 * @author Mustafa
 * @version 1.0.
 */
@Service
public class KafkaConsumerService {

    /**
     * Getting kafka message.
     * @param message message.
     */
    @KafkaListener(topics = "my_topic", groupId = "my-group")
    public void consumeMessage(String message) {
        System.out.println("Получено сообщение из Kafka: " + message);
    }
}

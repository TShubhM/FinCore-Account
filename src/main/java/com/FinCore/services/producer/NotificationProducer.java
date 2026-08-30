package com.FinCore.services.producer;

import com.FinCore.dto.NotificationRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducer {

    private static final String TOPIC = "notification-demo";

    private final KafkaTemplate<String, NotificationRequest> kafkaTemplate;

    public NotificationProducer(
            KafkaTemplate<String, NotificationRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(NotificationRequest request) {

        kafkaTemplate.send(
                TOPIC,
                request.getRecipient(),
                request
        );
    }
}
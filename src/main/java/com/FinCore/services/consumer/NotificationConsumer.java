package com.FinCore.services.consumer;

import com.FinCore.dto.NotificationRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {
//Spring starts the application and creates a Kafka consumer. - @KafkaListener
    @KafkaListener(
            topics = "notification-demo",
            groupId = "notification-group"
    )
    public void consume(NotificationRequest request) {

        System.out.println("Message received:");
        System.out.println("Recipient : " + request.getRecipient());
        System.out.println("Message   : " + request.getMessage());
        System.out.println("Type      : " + request.getType());
    }
}
package com.FinCore.services;

import com.FinCore.dto.NotificationRequest;
import com.FinCore.services.producer.NotificationProducer;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationProducer producer;

    public NotificationService(NotificationProducer producer) {
        this.producer = producer;
    }

    public void sendNotification(NotificationRequest request) {

        producer.sendNotification(request);
    }
}
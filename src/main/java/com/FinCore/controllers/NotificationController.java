package com.FinCore.controllers;

import com.FinCore.dto.NotificationRequest;
import com.FinCore.services.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(
            @Valid @RequestBody NotificationRequest request) {

        notificationService.sendNotification(request);

        return ResponseEntity.ok("Notification sent to Kafka");
    }
}
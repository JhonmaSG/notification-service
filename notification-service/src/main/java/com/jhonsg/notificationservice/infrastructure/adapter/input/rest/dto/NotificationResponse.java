package com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto;

import com.jhonsg.notificationservice.domain.model.NotificationStatus;
import com.jhonsg.notificationservice.domain.model.NotificationType;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponse(
        UUID id,
        NotificationType type,
        String recipient,
        String subject,
        String message,
        NotificationStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
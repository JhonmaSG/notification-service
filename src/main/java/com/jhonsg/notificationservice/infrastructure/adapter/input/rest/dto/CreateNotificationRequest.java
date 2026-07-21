package com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto;

import com.jhonsg.notificationservice.domain.model.NotificationType;

public record CreateNotificationRequest (
        NotificationType type,
        String recipient,
        String subject,
        String message
    )
    {

    }

package com.jhonsg.notificationservice.application.command;

import com.jhonsg.notificationservice.domain.model.NotificationType;

public record CreateNotificationCommand(
        NotificationType type,
        String recipient,
        String subject,
        String message
) {

}

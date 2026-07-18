package com.jhonsg.notificationservice.application.command;

import com.jhonsg.notificationservice.domain.model.NotificationType;

public record CreatedNotificationCommand(
        NotificationType type,
        String to,
        String subject,
        String message
) {

}

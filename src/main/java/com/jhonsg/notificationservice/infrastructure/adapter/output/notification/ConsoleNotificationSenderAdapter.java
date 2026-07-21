package com.jhonsg.notificationservice.infrastructure.adapter.output.notification;

import com.jhonsg.notificationservice.application.port.output.NotificationSenderPort;
import com.jhonsg.notificationservice.domain.model.Notification;

public class ConsoleNotificationSenderAdapter implements NotificationSenderPort {

    @Override
    public void send(Notification notification) {

        System.out.println("""
                ===== NOTIFICATION =====
                Type    : %s
                To      : %s
                Subject : %s
                Message : %s
                ========================
                """.formatted(
                notification.getType(),
                notification.getRecipient(),
                notification.getSubject(),
                notification.getMessage()
        ));
    }
}
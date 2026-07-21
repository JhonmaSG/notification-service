package com.jhonsg.notificationservice.application.usecase;

import com.jhonsg.notificationservice.application.command.CreateNotificationCommand;
import com.jhonsg.notificationservice.application.port.output.NotificationPersistencePort;
import com.jhonsg.notificationservice.application.port.output.NotificationSenderPort;
import com.jhonsg.notificationservice.domain.model.Notification;

public class CreateNotificationUseCase {

    private final NotificationPersistencePort notificationPersistencePort;
    private final NotificationSenderPort notificationSenderPort;

    public CreateNotificationUseCase(
            NotificationPersistencePort notificationPersistencePort,
            NotificationSenderPort notificationSenderPort) {
        this.notificationPersistencePort = notificationPersistencePort;
        this.notificationSenderPort = notificationSenderPort;
    }

    public Notification execute(CreateNotificationCommand command) {

        Notification notification = new Notification(
                command.type(),
                command.recipient(),
                command.subject(),
                command.message()
        );

        Notification savedNotification = notificationPersistencePort.save(notification);

        notificationSenderPort.send(savedNotification);

        return savedNotification;
    }
}

package com.jhonsg.notificationservice.application.service;

import com.jhonsg.notificationservice.application.port.input.ListNotificationsUseCase;
import com.jhonsg.notificationservice.application.port.output.NotificationPersistencePort;
import com.jhonsg.notificationservice.domain.model.Notification;

import java.util.List;

public class ListNotificationsService implements ListNotificationsUseCase {

    private final NotificationPersistencePort notificationPersistencePort;

    public ListNotificationsService(
            NotificationPersistencePort notificationPersistencePort
    ) {
        this.notificationPersistencePort = notificationPersistencePort;
    }

    @Override
    public List<Notification> execute() {
        return notificationPersistencePort.findAll();
    }

}
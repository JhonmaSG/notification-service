package com.jhonsg.notificationservice.infrastructure.adapter.output.persistence;

import com.jhonsg.notificationservice.application.port.output.NotificationPersistencePort;
import com.jhonsg.notificationservice.domain.model.Notification;

import java.util.ArrayList;
import java.util.List;

public class InMemoryNotificationPersistenceAdapter implements NotificationPersistencePort {

    private final List<Notification> notifications = new ArrayList<>();

    public Notification save(Notification notification) {
        notifications.add(notification);
        return notification;
    }
}

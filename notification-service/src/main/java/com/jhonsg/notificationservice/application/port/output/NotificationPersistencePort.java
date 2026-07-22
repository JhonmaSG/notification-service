package com.jhonsg.notificationservice.application.port.output;

import com.jhonsg.notificationservice.domain.model.Notification;

import java.util.List;

public interface NotificationPersistencePort {

    Notification save(Notification notification);

    List<Notification> findAll();
}

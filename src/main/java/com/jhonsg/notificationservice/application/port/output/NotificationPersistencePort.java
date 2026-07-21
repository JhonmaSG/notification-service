package com.jhonsg.notificationservice.application.port.output;

import com.jhonsg.notificationservice.domain.model.Notification;

public interface NotificationPersistencePort {

    Notification save(Notification notification);
}

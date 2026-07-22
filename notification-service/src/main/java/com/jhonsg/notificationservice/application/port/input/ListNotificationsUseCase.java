package com.jhonsg.notificationservice.application.port.input;

import com.jhonsg.notificationservice.domain.model.Notification;

import java.util.List;

public interface ListNotificationsUseCase {

    List<Notification> execute();
}

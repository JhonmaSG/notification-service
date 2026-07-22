package com.jhonsg.notificationservice.application.port.input;

import com.jhonsg.notificationservice.application.command.CreateNotificationCommand;
import com.jhonsg.notificationservice.domain.model.Notification;

public interface CreateNotificationUseCase {

    Notification execute(CreateNotificationCommand command);
}

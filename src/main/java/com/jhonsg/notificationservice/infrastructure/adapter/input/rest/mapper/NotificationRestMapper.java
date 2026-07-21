package com.jhonsg.notificationservice.infrastructure.adapter.input.rest.mapper;

import com.jhonsg.notificationservice.application.command.CreateNotificationCommand;
import com.jhonsg.notificationservice.domain.model.Notification;
import com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto.CreateNotificationRequest;
import com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto.NotificationResponse;
import org.springframework.stereotype.Component;

@Component
public class NotificationRestMapper {

    public CreateNotificationCommand toCommand(CreateNotificationRequest request) {
        return new CreateNotificationCommand(
                request.type(),
                request.recipient(),
                request.subject(),
                request.message()
        );
    }

    public NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getType(),
                notification.getRecipient(),
                notification.getSubject(),
                notification.getMessage(),
                notification.getStatus(),
                notification.getCreatedAt(),
                notification.getUpdatedAt()
        );
    }
}
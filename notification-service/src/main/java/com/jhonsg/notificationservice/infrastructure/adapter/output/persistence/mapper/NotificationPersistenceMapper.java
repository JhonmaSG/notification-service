package com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.mapper;

import com.jhonsg.notificationservice.domain.model.Notification;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.entity.NotificationEntity;

public class NotificationPersistenceMapper {

    public NotificationEntity toEntity(Notification notification) {

        return NotificationEntity.builder()
                .id(notification.getId())
                .type(notification.getType())
                .recipient(notification.getRecipient())
                .subject(notification.getSubject())
                .message(notification.getMessage())
                .status(notification.getStatus())
                .createdAt(notification.getCreatedAt())
                .updatedAt(notification.getUpdatedAt())
                .build();
    }

    public Notification toDomain(NotificationEntity entity) {

        return new Notification(
                entity.getId(),
                entity.getType(),
                entity.getRecipient(),
                entity.getSubject(),
                entity.getMessage(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
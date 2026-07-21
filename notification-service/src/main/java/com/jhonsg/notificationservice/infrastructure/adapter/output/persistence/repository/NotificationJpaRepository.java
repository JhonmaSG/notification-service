package com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.repository;

import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NotificationJpaRepository
        extends JpaRepository<NotificationEntity, UUID> {
}
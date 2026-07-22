package com.jhonsg.notificationservice.infrastructure.adapter.output.persistence;

import com.jhonsg.notificationservice.application.port.output.NotificationPersistencePort;
import com.jhonsg.notificationservice.domain.model.Notification;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.entity.NotificationEntity;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.mapper.NotificationPersistenceMapper;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.repository.NotificationJpaRepository;

import java.util.List;

public class JpaNotificationPersistenceAdapter
        implements NotificationPersistencePort {

    private final NotificationJpaRepository repository;
    private final NotificationPersistenceMapper mapper;

    public JpaNotificationPersistenceAdapter(
            NotificationJpaRepository repository,
            NotificationPersistenceMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Notification save(Notification notification) {

        NotificationEntity entity = mapper.toEntity(notification);

        NotificationEntity savedEntity = repository.save(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<Notification> findAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
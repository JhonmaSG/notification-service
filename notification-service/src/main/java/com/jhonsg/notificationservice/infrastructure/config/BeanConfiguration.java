package com.jhonsg.notificationservice.infrastructure.config;

import com.jhonsg.notificationservice.application.port.output.NotificationPersistencePort;
import com.jhonsg.notificationservice.application.port.output.NotificationSenderPort;
import com.jhonsg.notificationservice.application.usecase.CreateNotificationUseCase;
import com.jhonsg.notificationservice.infrastructure.adapter.output.notification.ConsoleNotificationSenderAdapter;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.InMemoryNotificationPersistenceAdapter;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.JpaNotificationPersistenceAdapter;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.mapper.NotificationPersistenceMapper;
import com.jhonsg.notificationservice.infrastructure.adapter.output.persistence.repository.NotificationJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public NotificationSenderPort notificationSenderPort() {
        return new ConsoleNotificationSenderAdapter();
    }

    @Bean
    public CreateNotificationUseCase createNotificationUseCase(
            NotificationPersistencePort persistencePort,
            NotificationSenderPort senderPort
    ) {
        return new CreateNotificationUseCase(
                persistencePort,
                senderPort
        );
    }

    @Bean
    public NotificationPersistenceMapper notificationPersistenceMapper() {
        return new NotificationPersistenceMapper();
    }

    @Bean
    public NotificationPersistencePort notificationPersistencePort(
            NotificationJpaRepository repository,
            NotificationPersistenceMapper mapper
    ) {
        return new JpaNotificationPersistenceAdapter(repository, mapper);
    }
}

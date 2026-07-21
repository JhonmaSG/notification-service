    package com.jhonsg.notificationservice.domain.model;

    import lombok.Getter;

    import java.time.LocalDateTime;
    import java.util.UUID;

    @Getter
    public class Notification {

        private UUID id;
        private NotificationType type;
        private String recipient;
        private String subject;
        private String message;
        private NotificationStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        // Constructor para crear una nueva notificación
        public Notification(
                NotificationType type,
                String recipient,
                String subject,
                String message
        ) {
            this.id = UUID.randomUUID();
            this.type = type;
            this.recipient = recipient;
            this.subject = subject;
            this.message = message;
            this.status = NotificationStatus.PENDING;
            this.createdAt = LocalDateTime.now();
            this.updatedAt = LocalDateTime.now();
        }

        // Constructor para reconstruir desde persistencia
        public Notification(
                UUID id,
                NotificationType type,
                String recipient,
                String subject,
                String message,
                NotificationStatus status,
                LocalDateTime createdAt,
                LocalDateTime updatedAt
        ) {
            this.id = id;
            this.type = type;
            this.recipient = recipient;
            this.subject = subject;
            this.message = message;
            this.status = status;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
    }
    package com.jhonsg.notificationservice.domain.model;

    import lombok.Getter;

    import java.time.LocalDateTime;
    import java.util.UUID;

    @Getter
    public class Notification {

        private UUID id;
        private NotificationType type;
        private String to;
        private String subject;
        private String message;
        private NotificationStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Notification(
                NotificationType type,
                String to,
                String subject,
                String message
        ) {
            this.id = UUID.randomUUID();
            this.type = type;
            this.to = to;
            this.subject = subject;
            this.message = message;
            this.status = NotificationStatus.PENDING;

            LocalDateTime now = LocalDateTime.now();
            this.createdAt = now;
            this.updatedAt = now;

        }
    }
package com.jhonsg.notificationservice.infrastructure.adapter.input.rest.controller;

import com.jhonsg.notificationservice.application.command.CreateNotificationCommand;
import com.jhonsg.notificationservice.application.port.input.CreateNotificationUseCase;
import com.jhonsg.notificationservice.application.port.input.ListNotificationsUseCase;
import com.jhonsg.notificationservice.domain.model.Notification;
import com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto.CreateNotificationRequest;
import com.jhonsg.notificationservice.infrastructure.adapter.input.rest.dto.NotificationResponse;
import com.jhonsg.notificationservice.infrastructure.adapter.input.rest.mapper.NotificationRestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final CreateNotificationUseCase createNotificationUseCase;
    private final NotificationRestMapper notificationRestMapper;
    private final ListNotificationsUseCase listNotificationsUseCase;

    public NotificationController(
            CreateNotificationUseCase createNotificationUseCase,
            NotificationRestMapper notificationRestMapper,
            ListNotificationsUseCase listNotificationsUseCase) {
        this.createNotificationUseCase = createNotificationUseCase;
        this.notificationRestMapper = notificationRestMapper;
        this.listNotificationsUseCase = listNotificationsUseCase;
    }

    @PostMapping
    public ResponseEntity<NotificationResponse> create(
            @RequestBody CreateNotificationRequest request
    ) {

        CreateNotificationCommand command =
                notificationRestMapper.toCommand(request);

        Notification notification =
                createNotificationUseCase.execute(command);

        NotificationResponse response =
                notificationRestMapper.toResponse(notification);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> findAll() {

        List<Notification> notifications =
                listNotificationsUseCase.execute();

        List<NotificationResponse> response =
                notifications.stream()
                        .map(notificationRestMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

}
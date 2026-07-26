import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';
import { CommonModule } from '@angular/common';

import { NotificationService } from '../../services/notification.service';
import { Notification } from '../../models/notification.model';
import { StatCard } from '../../../../shared/components/stat-card/stat-card';
import { StatusBadge } from '../../../../shared/components/status-badge/status-badge';

@Component({
  selector: 'app-notification-page',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, StatCard, StatusBadge],
  templateUrl: './notification-page.html',
  styleUrl: './notification-page.css'
})
export class NotificationPage implements OnInit{

  // Propiedades
  notificationForm: FormGroup;
  notifications: Notification[] = [];

  total = 0;
  pending = 0;
  sent = 0;
  failed = 0;

  //Constructor
  constructor(
    private fb: FormBuilder,
    private notificationService: NotificationService
  ) {

    this.notificationForm = this.fb.group({
      type: ['EMAIL', Validators.required],
      recipient: ['', Validators.required],
      subject: ['', Validators.required],
      message: ['', Validators.required]
    });

  }

  // Lifecycle hooks
  ngOnInit(): void {
    this.loadNotifications();
  }

  //Eventos
  onSubmit(): void {

    if (this.notificationForm.invalid) {
      return;
    }

    this.notificationService
      .create(this.notificationForm.getRawValue())
      .subscribe({

        next: () => {

          this.notificationForm.reset({
            type: 'EMAIL'
          });

          this.loadNotifications();

          alert('Notification created successfully');

        },

        error: error => {

          console.error(error);

          alert('Error al crear la notificación');

        }

      });

  }

  loadNotifications(): void {

    this.notificationService
      .getAll()
      .subscribe({

        next: response => {

          this.notifications = response;

          this.calculateStatistics();

        },

        error: error => console.error(error)

      });

  }

  private calculateStatistics(): void {

    this.total = this.notifications.length;

    this.pending = this.notifications.filter(
      n => n.status === 'PENDING'
    ).length;

    this.sent = this.notifications.filter(
      n => n.status === 'SENT'
    ).length;

    this.failed = this.notifications.filter(
      n => n.status === 'FAILED'
    ).length;

  }

}
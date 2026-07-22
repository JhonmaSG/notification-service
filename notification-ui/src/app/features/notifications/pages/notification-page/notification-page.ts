import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  FormGroup,
  Validators
} from '@angular/forms';
import { CommonModule } from '@angular/common';

import { NotificationService } from '../../services/notification.service';
import { Notification } from '../../models/notification.model';

@Component({
  selector: 'app-notification-page',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './notification-page.html',
  styleUrl: './notification-page.css'
})
export class NotificationPage implements OnInit {

  notificationForm: FormGroup;
  notifications: Notification[] = [];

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

  ngOnInit(): void {

    this.loadNotifications();

  }

  onSubmit(): void {

    if (this.notificationForm.invalid) {
      return;
    }

    this.notificationService
      .create(this.notificationForm.getRawValue())
      .subscribe({

        next: () => {

          console.log('Creado correctamente');

          alert('Notificación creada');

          this.notificationForm.reset({
            type: 'EMAIL'
          });

          this.loadNotifications();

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

      },

      error: error => console.error(error)

    });

  }

}
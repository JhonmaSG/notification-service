import { Component, inject } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  FormGroup,
  Validators
} from '@angular/forms';

import { NotificationService } from '../../services/notification.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-notification-page',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './notification-page.html',
  styleUrl: './notification-page.css'
})
export class NotificationPage {

  notificationForm: FormGroup;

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

  onSubmit(): void {

  if (this.notificationForm.invalid) {
    return;
  }

  this.notificationService
      .create(this.notificationForm.getRawValue())
      .subscribe({

        next: response => {

          console.log('Creado correctamente');

          console.log(response);

          alert('Notificación creada');

          this.notificationForm.reset({
            type: 'EMAIL'
          });

        },

        error: error => {

          console.error(error);

          alert('Error al crear la notificación');

        }

      });

}

}
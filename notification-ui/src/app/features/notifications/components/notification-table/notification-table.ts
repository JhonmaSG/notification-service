import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { Notification } from '../../models/notification.model';

@Component({
  selector: 'app-notification-table',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './notification-table.html',
  styleUrl: './notification-table.css',
})
export class NotificationTable {

  @Input()
  notifications: Notification[] = [];
}

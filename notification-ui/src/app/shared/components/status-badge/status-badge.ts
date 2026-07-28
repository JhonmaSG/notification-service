import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { NotificationStatus } from '../../../features/notifications/models/notification-status.type';

interface StatusConfig {
  label: string;
  cssClass: string;
  icon: string;
}

@Component({
  selector: 'app-status-badge',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './status-badge.html',
  styleUrl: './status-badge.css'
})
export class StatusBadge {

  @Input() 
  status?: NotificationStatus;

  private readonly STATUS_CONFIG: Record<string, StatusConfig> = {

    PENDING: {
      label: 'Pending',
      cssClass: 'pending',
      icon: '🟡'
    },

    SENT: {
      label: 'Sent',
      cssClass: 'sent',
      icon: '🟢'
    },

    FAILED: {
      label: 'Failed',
      cssClass: 'failed',
      icon: '🔴'
    }

  };

  get config(): StatusConfig {

    return this.STATUS_CONFIG[this.status ?? ''] ?? {
      label: 'Unknown',
      cssClass: 'unknown',
      icon: '⚪'
    };
  }
}

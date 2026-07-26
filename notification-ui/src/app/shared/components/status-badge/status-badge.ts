import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-status-badge',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './status-badge.html',
  styleUrl: './status-badge.css'
})
export class StatusBadge {
  @Input() 
  status?: string;

  get label(): string {

    switch(this.status) {
      case 'PENDING':
        return 'Pendiente';
      
      case 'SENT':
        return 'Enviada';
      
      case 'FAILED':
        return 'Fallida';

      default:
        return 'Sin estado';
    }
  }

  get cssClass(): string {

    switch(this.status) {
      case 'PENDING':
        return 'Pendiente';
      
      case 'SENT':
        return 'Enviada';
      
      case 'FAILED':
        return 'Fallida';

      default:
        return 'Sin estado';
    }
  }
}

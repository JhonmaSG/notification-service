import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from '../../../../environments/environment';

import { CreateNotificationRequest } from '../dto/create-notification-request.dto';
import { Notification } from '../models/notification.model';

@Injectable({
  providedIn: 'root'
})
export class NotificationService {

  private http = inject(HttpClient);

  private api = `${environment.apiUrl}/notifications`;

  create(request: CreateNotificationRequest): Observable<Notification> {
    return this.http.post<Notification>(this.api, request);
  }

  getAll(): Observable<Notification[]> {
    return this.http.get<Notification[]>(this.api);
  }

}
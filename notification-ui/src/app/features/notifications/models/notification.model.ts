import { NotificationType } from "./notification-type.type";
import { NotificationStatus } from "./notification-status.type";

export interface Notification {
    id: string;

    type: NotificationType;

    recipient: string;

    subject: string;

    message: string;

    status?: NotificationStatus;

    createdAt?: string;

    updatedAt: string;
}   
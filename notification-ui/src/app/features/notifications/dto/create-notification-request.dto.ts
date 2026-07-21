export interface CreateNotificationRequest {
    type: string;

    recipiant: string;

    subject: string;

    message: string;
}
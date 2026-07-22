export interface CreateNotificationRequest {
    type: string;

    recipient: string;

    subject: string;

    message: string;
}
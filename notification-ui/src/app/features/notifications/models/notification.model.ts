export interface Notification {
    id: string;

    type: string;

    recipient: string;

    subject: string;

    message: string;

    status?: string;

    createdAt?: string;

    updatedAt: string;
}   
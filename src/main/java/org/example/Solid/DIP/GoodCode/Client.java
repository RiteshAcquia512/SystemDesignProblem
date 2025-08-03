package org.example.Solid.DIP.GoodCode;

public class Client {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService(new EmailService());
        notificationService.sendNotification("Hello, this is a message");

        NotificationService notificationService1 = new NotificationService(new SMSService());
        notificationService1.sendNotification("Hello, this is a message");
    }
}

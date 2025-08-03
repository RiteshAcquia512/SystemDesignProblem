package org.example.Solid.DIP.GoodCode;

public class SMSService implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("SMS: "+message);
    }
}

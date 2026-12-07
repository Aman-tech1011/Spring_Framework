package org.example.notification;

public class SMSNotification implements NotificationService{
    @Override
    public void notification(){
        System.out.println("SMS Notification");
    }
}

package org.example.notification;

public class EmailService implements NotificationService {
    @Override
    public void notification(){
        System.out.println("Notication send to your email");
    }
}

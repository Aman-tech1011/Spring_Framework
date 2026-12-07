package org.example;

import org.example.notification.EmailService;
import org.example.notification.NotificationService;
import org.example.notification.SMSNotification;

public class OrderService {
    NotificationService note=new SMSNotification();
    public void orderPlace(){
        System.out.println("Order placed");
        note.notification();
    }
}

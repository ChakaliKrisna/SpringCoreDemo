package org.springCore.Notification;

public class SmsService implements NotificationService{
    public void sendNotification(){
        System.out.println("Sms notification sent");
    }
}

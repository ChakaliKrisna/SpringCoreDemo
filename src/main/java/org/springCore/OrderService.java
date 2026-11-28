package org.springCore;

import org.springCore.Notification.EmailService;
import org.springCore.Notification.NotificationService;

public class OrderService {
    NotificationService notification;
     public OrderService(NotificationService notificationService){
         this.notification=notificationService;

    }

    public void placeOrder(){
        System.out.println("order placed");
        notification.sendNotification();;
    }



}

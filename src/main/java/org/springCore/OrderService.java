package org.springCore;

import org.springCore.Notification.EmailService;
import org.springCore.Notification.NotificationService;

public class OrderService {
    NotificationService notification;
     public OrderService(NotificationService notificationService){
         this.notification=notificationService; // constructor dependency injection

    }
    public OrderService(){

    }

    public void placeOrder(){
        System.out.println("order placed");
        notification.sendNotification();;
    }

    public void setNotification(NotificationService notification) {
        this.notification = notification; // dependency injection though setter and getter
    }
}

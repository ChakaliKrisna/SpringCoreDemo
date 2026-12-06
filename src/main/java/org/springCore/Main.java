package org.springCore;

import org.springCore.Notification.EmailService;
import org.springCore.Notification.FakeDummyEmailService;
import org.springCore.Notification.NotificationService;
import org.springCore.Notification.SmsService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");




        OrderService orderService=new OrderService();
        NotificationService EmailService =new EmailService();
        orderService.setNotification(new SmsService());
        orderService.placeOrder();
//        orderService.
//        NotificationService smsService=new SmsService();
//        System.out.println(smsService.a);


// Inversion of control
    }
}
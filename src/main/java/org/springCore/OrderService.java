package org.springCore;

import org.springCore.Notification.EmailService;
import org.springCore.Notification.NotificationService;
import org.springCore.Notification.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
//    NotificationService notification;
//     public OrderService(NotificationService notificationService){
//         this.notification=notificationService; // constructor dependency injection
//
//    }
//@Autowired
 final PaymentService  paymentService;
//    public OrderService(PaymentService paymentService){
//
//        this.paymentService = paymentService;
//    }




    @Autowired // constructor injection
    public  OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
    }


    public void placeOrder(){

        paymentService.pay();
        System.out.println("order placed");
    }

//    public void setNotification(NotificationService notification) {
//        this.notification = notification; // dependency injection though setter and getter
//    }


//    @Autowired // setter injection
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
}

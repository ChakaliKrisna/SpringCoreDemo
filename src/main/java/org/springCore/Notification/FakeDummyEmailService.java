package org.springCore.Notification;

public class FakeDummyEmailService implements NotificationService {


    @Override
    public void sendNotification() {
        System.out.println("fake dummy notification");
    }
}

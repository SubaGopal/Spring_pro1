package com.training;

import org.springframework.stereotype.Component;

@Component
public class NotificatioinService {
    public  void sendNotification(String name){

        System.out.println("Notification send to "+name);
    }
}

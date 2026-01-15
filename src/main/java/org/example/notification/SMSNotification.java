package org.example.notification;

public class SMSNotification implements Observer {
    
    private String phoneNumber;
    
    public SMSNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public void update(String message) {
        System.out.println("[Observer] SMS to " + phoneNumber + ": " + message);
    }
}

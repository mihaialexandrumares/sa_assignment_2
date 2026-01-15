package org.example.payment;

public class PayPalPayment implements PaymentStrategy {
    
    private String email;
    
    public PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("[Strategy] Processing PayPal payment...");
        System.out.println("[Strategy] PayPal Account: " + email);
        System.out.println("[Strategy] Amount charged: $" + amount);
        System.out.println("[Strategy] PayPal payment SUCCESSFUL!");
    }
}

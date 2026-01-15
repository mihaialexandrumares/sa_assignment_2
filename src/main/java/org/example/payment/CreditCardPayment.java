
package org.example.payment;

public class CreditCardPayment implements PaymentStrategy {
    
    private String cardNumber;
    
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    public CreditCardPayment() {
        this.cardNumber = "****-****-****-0000";
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("[Strategy] Processing Credit Card payment...");
        System.out.println("[Strategy] Card: " + maskCardNumber(cardNumber));
        System.out.println("[Strategy] Amount charged: $" + amount);
        System.out.println("[Strategy] Credit Card payment SUCCESSFUL!");
    }
    
    private String maskCardNumber(String card) {
        if (card.length() > 4) {
            return "****-****-****-" + card.substring(card.length() - 4);
        }
        return card;
    }
}

package org.example.command;

import org.example.entity.Order;
import org.example.notification.NotificationService;
import org.example.payment.PaymentStrategy;

public class PlaceOrderCommand implements OrderCommand {
    
    private final Order order;
    private PaymentStrategy paymentStrategy;
    private NotificationService notificationService;
    
    public PlaceOrderCommand(Order order) {
        this.order = order;
    }
    
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    @Override
    public void execute() {
        System.out.println("[Command] Executing PlaceOrderCommand for Order #" + order.getId());
        
        order.updateStatus("PROCESSING");
        if (paymentStrategy != null) {
            paymentStrategy.pay(order.getTotalAmount());
        }
        
        order.updateStatus("PAID");
        if (notificationService != null) {
            notificationService.notifyObservers("Order #" + order.getId() + " has been placed successfully!");
        }
        
        order.updateStatus("COMPLETED");
        System.out.println("[Command] Order #" + order.getId() + " placed successfully!");
    }
}

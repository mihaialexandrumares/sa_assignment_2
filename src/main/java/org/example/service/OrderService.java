package org.example.service;

import org.example.entity.Order;
import org.example.command.PlaceOrderCommand;
import org.example.handler.InventoryCheckHandler;
import org.example.handler.PaymentValidationHandler;
import org.example.notification.EmailNotification;
import org.example.notification.NotificationService;
import org.example.notification.SMSNotification;
import org.example.payment.CreditCardPayment;
import org.example.payment.PayPalPayment;
import org.example.payment.PaymentStrategy;
import org.example.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    private List<String> logs = new ArrayList<>();

    public Order createOrder(String customerName, double amount, String paymentMethod) {
        Order order = new Order(null, customerName, "PENDING", amount);
        logs.clear();

        logs.add("[CHAIN OF RESPONSIBILITY] Starting validation...");
        InventoryCheckHandler inventoryHandler = new InventoryCheckHandler();
        PaymentValidationHandler paymentHandler = new PaymentValidationHandler();
        inventoryHandler.setNext(paymentHandler);
        inventoryHandler.validate(order);
        logs.add("[CHAIN] Inventory check passed");
        logs.add("[CHAIN] Payment validation passed");

        logs.add("[STRATEGY] Processing payment with: " + paymentMethod);
        PaymentStrategy strategy;
        if ("paypal".equalsIgnoreCase(paymentMethod)) {
            strategy = new PayPalPayment(customerName + "@example.com");
        } else {
            strategy = new CreditCardPayment("****-****-****-1234");
        }
        strategy.pay(amount);
        logs.add("[STRATEGY] Payment successful: $" + amount);

        logs.add("[OBSERVER] Sending notifications...");
        NotificationService notificationService = new NotificationService();
        notificationService.addObserver(new EmailNotification(customerName + "@example.com"));
        notificationService.addObserver(new SMSNotification("+1-555-0000"));
        notificationService.notifyObservers("Order #" + order.getId() + " confirmed!");
        logs.add("[OBSERVER] Email sent to " + customerName + "@example.com");
        logs.add("[OBSERVER] SMS sent to +1-555-0000");

        logs.add("[COMMAND] Executing PlaceOrderCommand...");
        PlaceOrderCommand command = new PlaceOrderCommand(order);
        command.setPaymentStrategy(strategy);
        command.setNotificationService(notificationService);
        command.execute();
        logs.add("[COMMAND] Order completed successfully");

        Order savedOrder = orderRepository.save(order);
        logs.add("[DATABASE] Order saved to H2 with ID: " + savedOrder.getId());

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<String> getLogs() {
        return logs;
    }
}
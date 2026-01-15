package org.example.controller;

import org.example.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        model.addAttribute("logs", orderService.getLogs());
        return "index";
    }

    @PostMapping("/order")
    public String placeOrder(@RequestParam String customerName,
                             @RequestParam double amount,
                             @RequestParam String paymentMethod,
                             Model model) {
        orderService.createOrder(customerName, amount, paymentMethod);
        model.addAttribute("orders", orderService.getAllOrders());
        model.addAttribute("logs", orderService.getLogs());
        return "index";
    }
}
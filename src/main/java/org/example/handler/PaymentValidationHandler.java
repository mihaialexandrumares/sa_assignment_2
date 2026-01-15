
package org.example.handler;

import org.example.entity.Order;

public class PaymentValidationHandler extends OrderValidationHandler {
    
    @Override
    public void validate(Order order) {
        System.out.println("[Chain] PaymentValidationHandler: Validating payment...");
        
        // Validate that order has a positive amount
        if (order.getTotalAmount() > 0) {
            System.out.println("[Chain] Payment validation PASSED. Amount: $" + order.getTotalAmount());
            super.validate(order); // Pass to next handler
        } else {
            System.out.println("[Chain] Payment validation FAILED. Invalid amount!");
            // Don't call super.validate() - chain stops here
        }
    }
}

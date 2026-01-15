
package org.example.handler;

import org.example.entity.Order;

public class InventoryCheckHandler extends OrderValidationHandler {
    
    private int availableStock = 100; // Simulated stock
    
    @Override
    public void validate(Order order) {
        System.out.println("[Chain] InventoryCheckHandler: Checking stock...");
        
        // Check if we have enough stock (simulate with order amount as quantity)
        if (availableStock > 0) {
            System.out.println("[Chain] Inventory check PASSED. Stock available.");
            super.validate(order); // Pass to next handler
        } else {
            System.out.println("[Chain] Inventory check FAILED. Out of stock!");
            // Don't call super.validate() - chain stops here
        }
    }
    
    public void setAvailableStock(int stock) {
        this.availableStock = stock;
    }
}

package com.example.orders;

public class OrderService {

    private PaymentService paymentService;
    private InventoryService inventoryService;

    public OrderService(PaymentService paymentService,
                        InventoryService inventoryService) {
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public String placeOrder(Order order) {

        if (!inventoryService.isInStock(order.getProductId())) {
            return "OUT_OF_STOCK";
        }

        boolean paymentStatus =
                paymentService.processPayment(order.getAmount());

        return paymentStatus ? "ORDER_PLACED" : "PAYMENT_FAILED";
    }
}

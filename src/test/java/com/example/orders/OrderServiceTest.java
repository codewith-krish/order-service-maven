package com.example.orders;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentService paymentService;

    @Mock
    private InventoryService inventoryService;

    @InjectMocks
    private OrderService orderService;

    @Captor
    private ArgumentCaptor<Double> amountCaptor;

    @Test
    void testSuccessfulOrder() {
        Order order = new Order("P101", 500.0);

        when(inventoryService.isInStock("P101")).thenReturn(true);
        when(paymentService.processPayment(anyDouble())).thenReturn(true);

        String result = orderService.placeOrder(order);

        assertEquals("ORDER_PLACED", result);

        verify(paymentService).processPayment(amountCaptor.capture());
        assertEquals(500.0, amountCaptor.getValue());
    }

    @Test
    void testOutOfStock() {
        Order order = new Order("P102", 300.0);

        when(inventoryService.isInStock("P102")).thenReturn(false);

        String result = orderService.placeOrder(order);

        assertEquals("OUT_OF_STOCK", result);
        verifyNoInteractions(paymentService);
    }
}

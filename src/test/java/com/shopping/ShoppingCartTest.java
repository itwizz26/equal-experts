package com.shopping;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class ShoppingCartTest {
    private PriceClient mockClient;
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        mockClient = Mockito.mock(PriceClient.class);
        cart = new ShoppingCart(mockClient);
    }

    @Test
    void testEqualExpertsExampleScenario() {
        when(mockClient.getPrice("cornflakes")).thenReturn(new BigDecimal("2.52"));
        when(mockClient.getPrice("weetabix")).thenReturn(new BigDecimal("9.98"));

        cart.addProduct("cornflakes", 1);
        cart.addProduct("cornflakes", 1);
        cart.addProduct("weetabix", 1);
        CartState state = cart.calculateState();

        assertEquals(new BigDecimal("15.02"), state.subtotal(), "Subtotal mismatch");
        assertEquals(new BigDecimal("1.88"), state.tax(), "Tax mismatch");
        assertEquals(new BigDecimal("16.90"), state.total(), "Total mismatch");
    }
}
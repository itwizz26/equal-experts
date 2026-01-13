package com.shopping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {
    private final PriceClient priceClient;
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private static final BigDecimal TAX_RATE = new BigDecimal("0.125");

    public ShoppingCart(PriceClient priceClient) {
        this.priceClient = priceClient;
    }

    public void addProduct(String name, int quantity) {
        if (quantity <= 0) return;
        items.put(name, items.getOrDefault(name, 0) + quantity);
    }

    public CartState calculateState() {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (var entry : items.entrySet()) {
            BigDecimal price = priceClient.getPrice(entry.getKey());
            subtotal = subtotal.add(price.multiply(BigDecimal.valueOf(entry.getValue())));
        }

        BigDecimal finalSubtotal = subtotal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal tax = finalSubtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = finalSubtotal.add(tax).setScale(2, RoundingMode.HALF_UP);

        return new CartState(Collections.unmodifiableMap(items), finalSubtotal, tax, total);
    }
}

record CartState(Map<String, Integer> items, BigDecimal subtotal, BigDecimal tax, BigDecimal total) {}
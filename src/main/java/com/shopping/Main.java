package com.shopping;

public class Main {
    public static void main(String[] args) {
        PriceClient realClient = new PriceClient();
        ShoppingCart cart = new ShoppingCart(realClient);

        System.out.println("Adding items to cart...");
        cart.addProduct("cornflakes", 1);
        cart.addProduct("cornflakes", 1);
        cart.addProduct("weetabix", 1);

        CartState state = cart.calculateState();

        System.out.println("----------------------------");
        System.out.println("Cart Summary:");
        state.items().forEach((name, qty) -> 
            System.out.println("- " + name + " x " + qty)
        );
        System.out.println("----------------------------");
        System.out.println("Subtotal: " + state.subtotal());
        System.out.println("Tax:      " + state.tax());
        System.out.println("Total:    " + state.total());
        System.out.println("----------------------------");
    }
}
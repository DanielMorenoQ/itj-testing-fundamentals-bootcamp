package org.example;

import java.util.ArrayList;
import java.util.List;

// SRP - Single Reposability...
public class ShoppingCart {
    List<Item> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public int getItemCount() {
        return items.size();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public void clearItems() {
        items = new ArrayList<>();
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (Item items:
             items) {
            subtotal += items.getPrice();
        }
        return subtotal;
    }
}

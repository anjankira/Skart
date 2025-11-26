package com.SKart.Skart.Entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    public Cart() {}

    public Integer getId() {
        return id;
    }

    public List<CartItem> getItems() {
        return items;
    }

    // Add item to cart
    public void addItem(CartItem item) {
        items.add(item);
        item.setCart(this); // set the owning side
    }

    // Remove item from cart
    public void removeItem(CartItem item) {
        items.remove(item);
        item.setCart(null);
    }

    public void removeAllItems() {
        items.forEach(item -> item.setCart(null));
        items.clear();
    }

    // Calculate total dynamically
    public BigDecimal getTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : items) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}

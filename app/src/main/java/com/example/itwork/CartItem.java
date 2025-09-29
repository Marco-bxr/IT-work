package com.example.itwork;

import java.io.Serializable;

public class CartItem implements Serializable {
    private String name;
    private int qty;
    private double price;

    public CartItem(String name, int qty, double price) {
        this.name = name;
        this.qty = qty;
        this.price = price;
    }

    public String getName() { return name; }
    public int getQty() { return qty; }
    public double getPrice() { return price; }
}

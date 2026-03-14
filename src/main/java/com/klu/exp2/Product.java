package com.klu.exp2;

import javax.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    // Task 7a: Experimenting with ID strategies
    // @GeneratedValue(strategy = GenerationType.AUTO) // Default
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Best for MySQL (auto-increment)
    private int id;

    @Column(name = "product_name", nullable = false)
    private String name;

    private String description;
    private double price;
    private int quantity;

    // Constructors
    public Product() {}

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters...
}

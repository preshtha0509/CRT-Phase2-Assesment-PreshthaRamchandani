package com.example.demo.q7;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    private Long id;

    private double price;

    private String category;
}
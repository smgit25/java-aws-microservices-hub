package com.example.aws.model;

import lombok.Data;

import java.util.List;

@Data
public class Order {

    private String orderId;
    private String orderDate;
    private String status;
    private String currency;

    private Customer customer;
    private Address shippingAddress;
    private Address billingAddress;
    private List<Item> items;
    private Pricing pricing;
    private Payment payment;
    private Delivery delivery;

    public Order() {}

    // Getters & Setters
}

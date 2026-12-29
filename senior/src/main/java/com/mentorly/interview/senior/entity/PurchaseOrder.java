package com.mentorly.interview.senior.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class PurchaseOrder {

    @Id
    @GeneratedValue
    private Long id;

    private String product;

    protected PurchaseOrder() {
    }

    public PurchaseOrder(String product) {
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }
}

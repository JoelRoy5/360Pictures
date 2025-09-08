package com.PIC360.controller;

public class OrderRequest {
    private String name;
    private String email;
    private String packageType;
    // Add getters and setters

    @Override
    public String toString() {
        return "OrderRequest{name='" + name + "', email='" + email + "', packageType='" + packageType + "'}";
    }
}

package com.CryptoTracker.model;

public class CryptonCoin {
    private String id;
    private String name;
    private double price;
    private double change24h;

    public CryptonCoin() {
    }
    public CryptonCoin(String id, String name, double price, double change24h) {
        this.id = id;
        this.change24h = change24h;
        this.price = price;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getChange24h() {
        return change24h;
    }

    public void setChange24h(double change24h) {
        this.change24h = change24h;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }




}

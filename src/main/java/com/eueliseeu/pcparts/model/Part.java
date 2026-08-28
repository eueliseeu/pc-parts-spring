package com.eueliseeu.pcparts.model;

public class Part {

    private Long id;
    private String name;
    private String category;
    private double price;
    private boolean purchased;

    public Part() {
    }

    public Part(Long id, String name, String category, double price, boolean purchased) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.purchased = purchased;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isPurchased() {
        return purchased;
    }

    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }
}

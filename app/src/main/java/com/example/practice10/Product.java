package com.example.practice10;

public class Product {
    private String name;
    private int count;
    private String unit;

    public Product(String name, String unit) {
        this.name = name;
        this.count = 0;
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }

    public int getCount() {
        return count;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void incrementCount() {
        count++;
    }

    public void decrementCount() {
        if (count > 0) {
            count--;
        }
    }
}
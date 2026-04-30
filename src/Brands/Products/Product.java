package Brands.Products;

import Brands.Brand;

public abstract class Product {
    private int id;
    private String modelName;
    private double basePrice;
    private Brand brand;

    public Product(int id, String modelName, double basePrice, Brand brand) {
        this.id = id;
        this.modelName = modelName;
        this.basePrice = basePrice;
        this.brand = brand;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public abstract String getDetails();
}

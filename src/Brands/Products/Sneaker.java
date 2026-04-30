package Brands.Products;

import Brands.Brand;

import java.util.HashMap;
import java.util.Map;

public class Sneaker extends Product {
    private boolean isLimitedEdition;
    private String colorWay;
    private Map<String, Integer> sizesStock;

    public  Sneaker(int id, String modelName, double basePrice, Brand brand, boolean isLimitedEdition, String colorWay) {
        super(id, modelName, basePrice, brand);
        this.isLimitedEdition = isLimitedEdition;
        this.colorWay = colorWay;
        this.sizesStock = new HashMap<>();
    }

    public boolean isLimitedEdition() {
        return isLimitedEdition;
    }

    public void setLimitedEdition(boolean limitedEdition) {
        isLimitedEdition = limitedEdition;
    }

    public String getColorWay() {
        return colorWay;
    }

    public void setColorWay(String colorWay) {
        this.colorWay = colorWay;
    }

    public void addStock(String size, int quantity) {
        sizesStock.put(size, sizesStock.getOrDefault(size, 0) + quantity);
    }

    public Map<String, Integer> getSizesStock() {
        return sizesStock;
    }

    public void setSizesStock(Map<String, Integer> sizesStock) {
        this.sizesStock = sizesStock;
    }

    @Override
    public String getDetails() {
        return "[Sneaker] " + getModelName() + " - " + getBrand().getName() +
                " | €" + getBasePrice() +
                " | Limited: " + isLimitedEdition +
                " | Colorway: " + colorWay +
                " | Stock: " + sizesStock;
    }
}

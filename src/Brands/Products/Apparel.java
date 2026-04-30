package Brands.Products;

import Brands.Brand;

public class Apparel extends Product {
    private String material;
    private TypeApparel type;

    public Apparel(int id, String modelName, double basePrice, Brand brand,String material, TypeApparel type) {
        super(id, modelName, basePrice, brand);
        this.material = material;
        this.type = type;
    }

    @Override
    public String getDetails() {
        return "[Apparel] " + getModelName() + " - " + getBrand().getName() +
                " | €" + getBasePrice() +
                " | Type: " + type +
                " | Material: " + material;
    }
}

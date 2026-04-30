package Shop;

import Brands.Products.Product;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private static List<Product> products;

    public InventoryManager() {
        products = new ArrayList<>();
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        InventoryManager.products = products;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void showInventory() {
        System.out.println("=== INVENTORY ===");
        for (Product p : products) {
            System.out.println(p.getDetails());
        }
        products.sort((p1, p2) -> Integer.compare(p1.getId(),p2.getId()));
    }

    public List<Product> findByBrand(String brandName) {
        List<Product> result = new ArrayList<>();
        products.stream().filter(p -> p.getBrand().getName().equals(brandName)).forEach(result::add);
        return result;
    }

    public double calculateTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getBasePrice();
        }
        return total;
    }
}

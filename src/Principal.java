import Brands.Brand;
import Brands.Products.Apparel;
import Brands.Products.Product;
import Brands.Products.Sneaker;
import Brands.Products.TypeApparel;
import Shop.InventoryManager;

public class Principal {
        public static void main(String[] args) {
            InventoryManager manager = new InventoryManager();

            // Marcas
            Brand nike = new Brand("Nike", "USA", 10);
            Brand adidas = new Brand("Adidas", "Germany", 9);

            // Apparel
            Apparel a1 = new Apparel(3, "Nike Hoodie", 90, nike, "Cotton", TypeApparel.HOODIE);
            Apparel a2 = new Apparel(4, "Adidas T-Shirt", 45, adidas, "Polyester", TypeApparel.TSHIRT);

            // Sneakers

            Sneaker s2 = new Sneaker(2, "Yeezy Boost 350", 220, adidas, true, "Zebra");
            s2.addStock("41", 4);
            s2.addStock("43", 6);
            s2.addStock("45", 1);

            Sneaker s1 = new Sneaker(1, "Air Jordan 1", 180, nike, true, "Bred");
            s1.addStock("40", 5);
            s1.addStock("42", 3);
            s1.addStock("44", 2);


            // Añadir al inventario
            manager.addProduct(s1);
            manager.addProduct(s2);
            manager.addProduct(a1);
            manager.addProduct(a2);

            // Mostrar inventario
            manager.showInventory();

            // Buscar por marca
            System.out.println("\n=== NIKE PRODUCTS ===");
            for (Product p : manager.findByBrand("Nike")) {
                System.out.println(p.getDetails());
            }

            // Valor total
            System.out.println("\nTotal Inventory Value: €" + manager.calculateTotalValue());
        }
}

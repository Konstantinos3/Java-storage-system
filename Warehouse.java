import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private final List<Product> products = new ArrayList<>();

    private Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void displayDetails() {
        if (products.isEmpty()) {
            System.out.println("The warehouse is empty.");
            return;
        }
        for (Product p : products) {
            p.displayDetails();
            System.out.println("--------------------");
        }
    }

    public boolean addProduct(Product product) {
        if (findById(product.getId()) != null) {
            System.out.println("A product with ID " + product.getId() + " already exists.");
            return false;
        }
        products.add(product);
        return true;
    }

    public void searchProductById(int id) {
        Product p = findById(id);
        if (p == null) {
            System.out.println("Product with ID " + id + " not found.");
        } else {
            p.displayDetails();
        }
    }

    public void updateStock(int id, int newQuantity) {
        Product p = findById(id);
        if (p == null) {
            System.out.println("Product with ID " + id + " not found.");
        } else {
            p.setStockQuantity(newQuantity);
            System.out.println("Stock updated.");
        }
    }

    public double calculateTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getStockQuantity();
        }
        return total;
    }
}
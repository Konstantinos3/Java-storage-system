public abstract class Product {
    private int id;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int id, String productName, double price, int stockQuantity) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
      public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters: change the value
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public abstract double calculateTotalValue();

    public abstract void displayDetails();
}


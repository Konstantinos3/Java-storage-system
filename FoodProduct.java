class FoodProduct extends Product {
    private String expirationDate;

    public FoodProduct(int id, String productName, double price, int stockQuantity, String expirationDate) {
        super(id, productName, price, stockQuantity);
        this.expirationDate = expirationDate;
    }

    @Override
    public double calculateTotalValue() {
        return getPrice() * getStockQuantity();
    }

    @Override
    public void displayDetails() {
        System.out.println("Food Product ID: " + getId());
        System.out.println("Name: " + getProductName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Stock Quantity: " + getStockQuantity());
        System.out.println("Expiration Date: " + expirationDate);
    }
}

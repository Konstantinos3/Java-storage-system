class ElectronicProduct extends Product {
    private int warrantyPeriod; // in months

    public ElectronicProduct(int id, String productName, double price, int stockQuantity, int warrantyPeriod) {
        super(id, productName, price, stockQuantity);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public double calculateTotalValue() {
        return getPrice() * getStockQuantity();
    }

    @Override
    public void displayDetails() {
        System.out.println("Electronic Product ID: " + getId());
        System.out.println("Name: " + getProductName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Stock Quantity: " + getStockQuantity());
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
    }
}
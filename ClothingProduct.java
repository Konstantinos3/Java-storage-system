class ClothingProduct extends Product {
    private String size;

    public ClothingProduct(int id, String productName, double price, int stockQuantity, String size) {
        super(id, productName, price, stockQuantity);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public double calculateTotalValue() {
        return getPrice() * getStockQuantity();
    }

    @Override
    public void displayDetails() {
        System.out.println("Clothing Product ID: " + getId());
        System.out.println("Name: " + getProductName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Stock Quantity: " + getStockQuantity());
        System.out.println("Size: " + size);
    }
}

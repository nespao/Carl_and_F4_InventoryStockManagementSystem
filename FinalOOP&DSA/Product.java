public class Product extends InventoryItem {
    private Category category;
    private final StockDetails stockDetails;

    public Product(
        String id,
        String name,
        Category category,
        double price,
        int quantity,
        int reorderLevel
    ) {
        super(id, name, price);

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        this.category = category;
        this.stockDetails = new StockDetails(
            quantity, reorderLevel
        );

        category.addProduct(this);
    }

    public Category getCategory() {
        return category;
    }

    public StockDetails getStockDetails() {
        return stockDetails;
    }

    public String getProductType() {
        return "General";
    }

    public void setCategory(Category newCategory) {
        if (newCategory == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        if (category != newCategory) {
            category.removeProduct(this);
            category = newCategory;
            category.addProduct(this);
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("PRODUCT DETAILS");
        System.out.println("----------------------------------------");
        System.out.println("Product ID: " + getId());
        System.out.println("Product Name: " + getName());
        System.out.println("Product Type: " + getProductType());
        System.out.println("Category: " + category.getName());
        System.out.printf("Price: PHP %.2f%n", getPrice());
        System.out.println("Available Quantity: " + stockDetails.getQuantity());
        System.out.println("Reorder Level: " + stockDetails.getReorderLevel());
        System.out.println("----------------------------------------");
    }
}

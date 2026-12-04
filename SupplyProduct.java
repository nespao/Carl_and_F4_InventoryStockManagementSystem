public class SupplyProduct extends Product {

    public SupplyProduct(
        String id,
        String name,
        Category category,
        double price,
        int quantity,
        int reorderLevel
    ) {
        super(id, name, category, price, quantity, reorderLevel);
    }

    @Override
    public String getProductType() {
        return "Supply Product";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
    }
}

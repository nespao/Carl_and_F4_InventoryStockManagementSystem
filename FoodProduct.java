public class FoodProduct extends Product {

    public FoodProduct(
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
        return "Food Product";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
    }
}

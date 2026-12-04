public class StockDetails {
    private int quantity;
    private int reorderLevel;

    public StockDetails(int quantity, int reorderLevel) {
        setQuantity(quantity);
        setReorderLevel(reorderLevel);
    }

    public int getQuantity() {
        return quantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public void setReorderLevel(int reorderLevel) {
        if (reorderLevel < 0) {
            throw new IllegalArgumentException("Reorder level cannot be negative.");
        }
        this.reorderLevel = reorderLevel;
    }

    public void stockIn(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Stock-in amount must be greater than zero.");
        }

        if (quantity > Integer.MAX_VALUE - amount) {
            throw new IllegalArgumentException("Quantity exceeds the allowed limit.");
        }

        quantity += amount;
    }

    public void stockOut(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Stock-out amount must be greater than zero.");
        }

        if (amount > quantity) {
            throw new IllegalArgumentException("Insufficient stock. Available quantity: " + quantity);
        }

        quantity -= amount;
    }

    public boolean isLowStock() {
        return quantity <= reorderLevel;
    }
}

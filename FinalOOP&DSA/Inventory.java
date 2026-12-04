import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class Inventory {
    private final LinkedList<Product> products;
    private final ArrayList<Category> categories;
    private final Stack<Transaction> transactions;
    private int transactionCounter;

    public Inventory() {
        products = new LinkedList<>();
        categories = new ArrayList<>();
        transactions = new Stack<>();
        transactionCounter = 1;
    }

    public Category getOrCreateCategory(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty.");
        }

        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(name.trim())) {
                return category;
            }
        }

        Category newCategory = new Category(name);
        categories.add(newCategory);
        return newCategory;
    }

    public boolean addProduct(Product product) {
        if (product == null) {
            return false;
        }

        if (findProduct(product.getId()) != null) {
            Category unusedCategory = product.getCategory();
            unusedCategory.removeProduct(product);

            if (unusedCategory.isEmpty()) {
                categories.remove(unusedCategory);
            }
            return false;
        }

        Category correctCategory =
            getOrCreateCategory(product.getCategory().getName());

        product.setCategory(correctCategory);
        products.add(product);

        return true;
    }

    public Product findProduct(String id) {
        if (id == null) {
            return null;
        }

        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id.trim())) {
                return product;
            }
        }

        return null;
    }

    public ArrayList<Product> searchByName(String keyword) {
        ArrayList<Product> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword.trim().toLowerCase())) {
                results.add(product);
            }
        }

        return results;
    }

    public boolean updateProduct(
        String id,
        String newName,
        String categoryName,
        double newPrice,
        int newReorderLevel
    ) {
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }

        if (!Double.isFinite(newPrice) || newPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative or invalid.");
        }

        if (newReorderLevel < 0) {
            throw new IllegalArgumentException("Reorder level cannot be negative.");
        }

        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }

        Category oldCategory = product.getCategory();
        Category newCategory = getOrCreateCategory(categoryName);

        product.setName(newName);
        product.setPrice(newPrice);
        product.getStockDetails().setReorderLevel(newReorderLevel);
        product.setCategory(newCategory);

        if (oldCategory != newCategory && oldCategory.isEmpty()) {
            categories.remove(oldCategory);
        }

        return true;
    }

    public boolean deleteProduct(String id) {
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        Category category = product.getCategory();

        category.removeProduct(product);
        products.remove(product);

        if (category.isEmpty()) {
            categories.remove(category);
        }

        return true;
    }

    public boolean updateStock(
        String id,
        int quantity,
        String type
    ) {
        Product product = findProduct(id);

        if (product == null) {
            return false;
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be empty.");
        }

        String transactionType = type.trim();

        if (transactionType.equalsIgnoreCase("STOCK IN")) {
            transactionType = "STOCK IN";
            product.getStockDetails().stockIn(quantity);

        } else if (transactionType.equalsIgnoreCase("STOCK OUT")) {
            transactionType = "STOCK OUT";
            product.getStockDetails().stockOut(quantity);

        } else {
            throw new IllegalArgumentException("Invalid transaction type.");
        }

        String transactionId =
            String.format("TRX-%03d", transactionCounter++);

        Transaction transaction = new Transaction(
            transactionId,
            product.getId(),
            product.getName(),
            transactionType,
            quantity
        );

        transactions.push(transaction);
        return true;
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("\nNo products available.");
            return;
        }

        System.out.println("\n==============================================================");
        System.out.println("                       INVENTORY PRODUCTS");
        System.out.println("==============================================================");

        System.out.printf(
            "%-12s %-18s %-16s %-13s %10s%n",
            "ID", "PRODUCT NAME", "CATEGORY", "PRICE", "QUANTITY"
        );

        System.out.println("------------------------------------------------------------------------------------------");

        for (Product product : products) {
            String name = product.getName();
            String category = product.getCategory().getName();

            System.out.printf(
                "%-12s %-18s %-16s PHP %.2f %10d%n",
                product.getId(),
                name,
                category,
                product.getPrice(),
                product.getStockDetails().getQuantity()
            );
        }

        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("Total Products: " + products.size());
        System.out.println("==========================================================================================");
    }

    public void displayLowStock() {
        boolean found = false;

        System.out.println("\n========== LOW-STOCK PRODUCTS ==========");

        for (Product product : products) {
            if (product.getStockDetails().isLowStock()) {
                System.out.println(
                    product.getId() + " | " +
                    product.getName() + " | Quantity: " +
                    product.getStockDetails().getQuantity() +
                    " | Reorder Level: " +
                    product.getStockDetails().getReorderLevel()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products found.");
        }

        System.out.println("========================================");
    }

    public void sortProducts() {
        if (products.isEmpty()) {
            System.out.println("\nNo products to sort.");
            return;
        }

        System.out.println("\nBEFORE SORTING:");
        displayProducts();

        Product[] array = products.toArray(new Product[0]);

        for (int i = 0; i < array.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {
                String category1 =
                    array[j].getCategory().getName();

                String category2 =
                    array[j + 1].getCategory().getName();

                int comparison =
                    category1.compareToIgnoreCase(category2);

                if (comparison == 0) {
                    comparison = array[j].getName()
                        .compareToIgnoreCase(array[j + 1].getName());
                }

                if (comparison > 0) {
                    Product temporary = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temporary;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        products.clear();

        for (Product product : array) {
            products.add(product);
        }

        System.out.println("\nAFTER SORTING:");
        displayProducts();
    }

    public void displayTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("\nNo transaction records available.");
            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (int i = transactions.size() - 1; i >= 0; i--) {
            transactions.get(i).displayTransaction();
        }

        System.out.println("Total Transactions: " + transactions.size());
        System.out.println("==========================================");
    }

    public void displayReport() {
        int totalQuantity = 0;
        int lowStockCount = 0;
        double totalValue = 0;

        for (Product product : products) {
            int quantity = product.getStockDetails().getQuantity();

            totalQuantity += quantity;
            totalValue += product.getPrice() * quantity;

            if (product.getStockDetails().isLowStock()) {
                lowStockCount++;
            }
        }

        System.out.println("\n========================================");
        System.out.println("             INVENTORY REPORT");
        System.out.println("========================================");
        System.out.println("Total Products: " + products.size());
        System.out.println("Total Categories: " + categories.size());
        System.out.println("Total Stock Units: " + totalQuantity);
        System.out.printf("Total Inventory Value: PHP %.2f%n", totalValue);
        System.out.println("Low-Stock Products: " + lowStockCount);
        System.out.println("Total Transactions: " + transactions.size());
        System.out.println("========================================");
    }

    public void displayProductDetails(Product product) {
        if (product != null) {
            product.displayDetails();
        }
    }

    public int getProductCount() {
        return products.size();
    }
}

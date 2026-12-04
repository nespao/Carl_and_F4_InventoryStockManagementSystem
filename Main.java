import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("     INVENTORY AND STOCK MANAGEMENT");
            System.out.println("========================================");
            System.out.println("[1]  Add Product");
            System.out.println("[2]  View All Products");
            System.out.println("[3]  Search Product");
            System.out.println("[4]  Update Product");
            System.out.println("[5]  Delete Product");
            System.out.println("[6]  Stock In");
            System.out.println("[7]  Stock Out");
            System.out.println("[8]  View Low-Stock Products");
            System.out.println("[9]  Sort Products");
            System.out.println("[10] View Transaction History");
            System.out.println("[11] View Inventory Report");
            System.out.println("[0]  Exit");
            System.out.println("========================================");

            choice = readInt("Enter your choice: ", 0);

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    inventory.displayProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    stockIn();
                    break;
                case 7:
                    stockOut();
                    break;
                case 8:
                    inventory.displayLowStock();
                    break;
                case 9:
                    inventory.sortProducts();
                    break;
                case 10:
                    inventory.displayTransactionHistory();
                    break;
                case 11:
                    inventory.displayReport();
                    break;
                case 0:
                    System.out.println(
                        "\nThank you for using the system!"
                    );
                    break;
                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void addProduct() {
        System.out.println("\n========== ADD PRODUCT ==========");

        String id = readText("Enter Product ID: ");

        if (inventory.findProduct(id) != null) {
            System.out.println("Error: Product ID already exists.");
            return;
        }

        String name = readText("Enter Product Name: ");
        String categoryName = readText("Enter Category: ");
        double price = readDouble("Enter Price: ", 0);
        int quantity = readInt("Enter Initial Quantity: ", 0);
        int reorderLevel = readInt("Enter Reorder Level: ", 0);

        System.out.println("\nSelect Product Type:");
        System.out.println("[1] Food Product");
        System.out.println("[2] Supply Product");

        int type = readInt("Enter choice: ", 1);

        if (type != 1 && type != 2) {
            System.out.println("Invalid product type.");
            return;
        }

        try {
            Category category =
                inventory.getOrCreateCategory(categoryName);

            Product product;

            if (type == 1) {
                product = new FoodProduct(
                    id, name, category, price, quantity, reorderLevel
                );
            } else {
                product = new SupplyProduct(
                    id, name, category, price, quantity, reorderLevel
                );
            }

            if (inventory.addProduct(product)) {
                System.out.println("\nProduct successfully added!");
            } else {
                System.out.println("Unable to add product.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchProduct() {
        System.out.println("\n========== SEARCH PRODUCT ==========");
        System.out.println("[1] Search by Product ID");
        System.out.println("[2] Search by Product Name");

        int choice = readInt("Enter choice: ", 1);

        if (choice == 1) {
            String id = readText("Enter Product ID: ");
            Product product = inventory.findProduct(id);

            if (product != null) {
                inventory.displayProductDetails(product);
            } else {
                System.out.println("Product not found.");
            }

        } else if (choice == 2) {
            String keyword =
                readText("Enter Product Name or Keyword: ");

            ArrayList<Product> results =
                inventory.searchByName(keyword);

            if (results.isEmpty()) {
                System.out.println("No matching products found.");
            } else {
                System.out.println("\nSearch Results:");

                for (Product product : results) {
                    inventory.displayProductDetails(product);
                }
            }

        } else {
            System.out.println("Invalid search option.");
        }
    }

    private static void updateProduct() {
        System.out.println("\n========== UPDATE PRODUCT ==========");

        if (inventory.getProductCount() == 0) {
            System.out.println("No products available.");
            return;
        }

        inventory.displayProducts();

        String id = readText("\nEnter Product ID to update: ");
        Product product = inventory.findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("\nCurrent Product Details:");
        inventory.displayProductDetails(product);

        String newName = readText("Enter New Product Name: ");
        String newCategory = readText("Enter New Category: ");
        double newPrice = readDouble("Enter New Price: ", 0);
        int newReorderLevel =
            readInt("Enter New Reorder Level: ", 0);

        try {
            boolean updated = inventory.updateProduct(id, newName, newCategory, newPrice, newReorderLevel);

            if (updated) {
                System.out.println("\nProduct successfully updated!");
            } else {
                System.out.println("Unable to update product.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteProduct() {
        System.out.println("\n========== DELETE PRODUCT ==========");

        if (inventory.getProductCount() == 0) {
            System.out.println("No products available.");
            return;
        }

        inventory.displayProducts();

        String id = readText("\nEnter Product ID to delete: ");
        Product product = inventory.findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("\nProduct selected for deletion:");
        inventory.displayProductDetails(product);

        String confirmation = readText(
            "Are you sure you want to delete this product? (Y/N): "
        );

        if (confirmation.equalsIgnoreCase("Y")) {
            if (inventory.deleteProduct(id)) {
                System.out.println("Product successfully deleted.");
            } else {
                System.out.println("Unable to delete product.");
            }

        } else if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("Deletion cancelled.");
        } else {
            System.out.println(
                "Invalid confirmation. Deletion cancelled."
            );
        }
    }

    private static void showProductSelection() {
        System.out.println("\n========== PRODUCT SELECTION ==========");
        inventory.displayProducts();

        System.out.println(
            "Use the Product ID shown above to select an item."
        );
    }

    private static void stockIn() {
        System.out.println("\n========== STOCK IN ==========");

        if (inventory.getProductCount() == 0) {
            System.out.println("No products available.");
            return;
        }

        showProductSelection();

        String id = readText("\nEnter Product ID: ");
        Product product = inventory.findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println(
            "Selected Product: " + product.getName()
        );

        System.out.println(
            "Current Quantity: " +
            product.getStockDetails().getQuantity()
        );

        int quantity = readInt("Enter Quantity to Add: ", 1);

        try {
            if (inventory.updateStock(id, quantity, "STOCK IN")) {
                System.out.println("Stock successfully added!");

                System.out.println("New Quantity: " + product.getStockDetails().getQuantity());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void stockOut() {
        System.out.println("\n========== STOCK OUT ==========");

        if (inventory.getProductCount() == 0) {
            System.out.println("No products available.");
            return;
        }

        showProductSelection();

        String id = readText("\nEnter Product ID: ");
        Product product = inventory.findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int available =
            product.getStockDetails().getQuantity();

        System.out.println(
            "Selected Product: " + product.getName()
        );

        System.out.println(
            "Available Quantity: " + available
        );

        if (available == 0) {
            System.out.println("This product is out of stock.");
            return;
        }

        int quantity = readInt(
            "Enter Quantity to Remove: ", 1
        );

        try {
            if (inventory.updateStock(id, quantity, "STOCK OUT")) {
                System.out.println("Stock successfully removed!");

                System.out.println("Remaining Quantity: " + product.getStockDetails().getQuantity());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    private static int readInt(String message, int minimum) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (value >= minimum) {
                    return value;
                }

                System.out.println("Enter a number greater than or equal to " + minimum + ".");

            } catch (NumberFormatException e) {
                System.out.println(
                    "Please enter a valid whole number."
                );
            }
        }
    }

    private static double readDouble(
        String message,
        double minimum
    ) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value) && value >= minimum) {
                    return value;
                }

                System.out.println("Enter a valid number greater than or equal to " + minimum + ".");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }
}

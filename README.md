# Inventory and Stock Management System

## Project Overview

The **Inventory and Stock Management System** is a Java console-based application for managing products, categories, stock quantities, and inventory transactions. It allows users to maintain product records, monitor low-stock items, sort products, and view inventory summaries.

## Main Features

1. **Add Product** -- Register a product with its ID, name, category, price, initial quantity, reorder level, and product type.
2. **View All Products** -- Display the products currently stored in the inventory.
3. **Search Product** -- Search for a product using its ID or name.
4. **Update Product** -- Modify product information.
5. **Delete Product** -- Remove a product after reviewing its details and confirming the deletion.
6. **Stock In** -- Add to the available quantity and record the transaction.
7. **Stock Out** -- Deduct from the available quantity, provided sufficient stock is available, and record the transaction.
8. **View Low-Stock Products** -- Display products whose quantity is at or below their reorder level.
9. **Sort Products** -- Arrange products alphabetically by category, then by product name, using Bubble Sort.
10. **View Transaction History** -- Display stock transactions, with the latest transaction shown first.
11. **View Inventory Report** -- Show product and category totals, stock units, estimated inventory value, low-stock count, and transaction count.

## Object-Oriented Programming Concepts

The project demonstrates the following OOP concepts:

- **Encapsulation:** Class fields are private and are accessed or changed through methods.
- **Inheritance:** `Product` extends the abstract class `InventoryItem`. `FoodProduct` and `SupplyProduct` extend `Product`.
- **Abstraction:** `InventoryItem` is an abstract class that defines shared product information and the abstract `displayDetails()` method.
- **Polymorphism:** `FoodProduct` and `SupplyProduct` override methods such as `displayDetails()` and `getProductType()`.

### Class Relationships

- **Product and StockDetails:** Each product owns one `StockDetails` object.
- **Category and Product:** One category can contain multiple products; each product belongs to one category.
- **Inventory:** The `Inventory` class manages product records, categories, and transaction records.

## Data Structures and Sorting Algorithm

| Data Structure / Algorithm | Java Implementation | Purpose |
|---|---|---|
| LinkedList | `LinkedList<Product>` | Stores the product records managed by the inventory. |
| ArrayList | `ArrayList<Category>` | Stores the product categories. |
| ArrayList | `ArrayList<Product>` | Stores the products associated with each category. |
| Stack | `Stack<Transaction>` | Stores stock transaction records. |
| Bubble Sort | Manual Bubble Sort | Sorts products by category first, then by product name. |

The transaction history is displayed from newest to oldest. The sorting method compares adjacent products and swaps them when their category or, when categories match, their product name is in the wrong alphabetical order.

## Project Files

The Java source files are located in the `FinalOOP&DSA` folder.

| File | Description |
|---|---|
| `Main.java` | Contains the menu, user input, and program entry point. |
| `Inventory.java` | Manages products, categories, transactions, searching, sorting, and reports. |
| `InventoryItem.java` | Abstract parent class containing shared product fields. |
| `Product.java` | Represents a product and connects it to its category and stock details. |
| `FoodProduct.java` | Represents a food product. |
| `SupplyProduct.java` | Represents a supply product. |
| `Category.java` | Stores a category and its associated products. |
| `StockDetails.java` | Manages quantity, reorder level, and stock-in/stock-out operations. |
| `Transaction.java` | Stores information about a stock transaction. |

## Requirements

- Java Development Kit (JDK) installed.
- A Java IDE or a terminal/command prompt.

## How to Compile and Run

1. Open a terminal or command prompt.
2. Navigate to the `FinalOOP&DSA` folder.
3. Compile all Java files:

   ```bash
   javac *.java
   ```

4. Run the application:

   ```bash
   java Main
   ```

You can also open the `FinalOOP&DSA` folder in a Java IDE, make sure all nine `.java` files are in the same source folder, and run `Main.java`.

## Basic Usage

1. Run the program.
2. Select an option from the menu by entering its number.
3. Follow the prompts and provide the requested information.
4. Use **Stock In** or **Stock Out** to update product quantities.
5. Use **View Transaction History** to review stock activity.
6. Select **0 - Exit** to close the program.

## Input and Stock Validation

The application includes checks intended to prevent invalid product information and stock operations. For example, product prices, quantities, and reorder levels must not be negative. Stock-in and stock-out amounts must be positive, and stock-out operations cannot exceed the available quantity.

## Notes

- Product IDs are stored as strings, so IDs may contain letters, numbers, and hyphens (for example, `PROD-001`).
- The inventory value is calculated from each product's price multiplied by its current quantity.
- The application is a console-based academic project. It stores records in memory while the program is running; data is not saved to a permanent database or file.

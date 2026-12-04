import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class RetailStore {
    private final Scanner input = new Scanner(System.in);
    private final ArrayList<Product> products = new ArrayList<>();
    private final ArrayList<Transaction> transactions = new ArrayList<>();

    public RetailStore() {
        products.add(new Product(1, "Rice", "Food", 15000, 30));
        products.add(new Product(2, "Bread", "Food", 12000, 15));
        products.add(new Product(3, "Mineral Water", "Drinks", 5000, 40));
        products.add(new Product(4, "Soap", "Cleaning", 8000, 8));
        products.add(new Product(5, "Batteries", "Electronics", 25000, 6));
    }

    public static void main(String[] args) {
        new RetailStore().run();
    }

    public void run() {
        while (true) {
            System.out.println("\n--- RETAIL STORE ---");
            System.out.println("1. List products");
            System.out.println("2. Search products");
            System.out.println("3. New transaction");
            System.out.println("4. Daily sales report");
            System.out.println("5. Low stock products");
            System.out.println("6. Top selling products");
            System.out.println("0. Exit");

            int choice = readInt("Choose a menu: ");
            switch (choice) {
                case 1: listProducts(); break;
                case 2: searchProducts(); break;
                case 3: createTransaction(); break;
                case 4: dailyReport(); break;
                case 5: lowStock(); break;
                case 6: topProducts(); break;
                case 0: return;
                default: System.out.println("Invalid menu.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {
            System.out.println("\nInput closed.");
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            try {
                long value = Long.parseLong(readLine(prompt));
                if (value >= 0) return value;
                System.out.println("Amount cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private void listProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private void searchProducts() {
        String keyword = readLine("Enter a name or category: ").toLowerCase();
        if (keyword.isEmpty()) {
            System.out.println("Search cannot be empty.");
            return;
        }
        boolean found = false;
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword)
                    || product.getCategory().toLowerCase().contains(keyword)) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) System.out.println("No products found.");
    }

    private Product findProduct(int id) {
        for (Product product : products) {
            if (product.getId() == id) return product;
        }
        return null;
    }

    private void createTransaction() {
        ArrayList<TransactionItem> items = new ArrayList<>();
        listProducts();

        while (true) {
            int id = readInt("Enter product ID (0 to finish): ");
            if (id == 0) break;
            Product product = findProduct(id);
            if (product == null) {
                System.out.println("Product not found.");
                continue;
            }
            TransactionItem existing = null;
            for (TransactionItem item : items) {
                if (item.getProduct() == product) existing = item;
            }
            int quantity = readInt("Enter quantity: ");
            // Include items already in the cart when checking available stock.
            int currentQuantity = existing == null ? 0 : existing.getQuantity();
            if (quantity <= 0 || quantity > product.getStock() - currentQuantity) {
                System.out.println("Invalid quantity or insufficient stock.");
                continue;
            }
            if (existing == null) {
                items.add(new TransactionItem(product, quantity));
            } else {
                existing.addQuantity(quantity);
            }
        }

        if (items.isEmpty()) {
            System.out.println("No items selected.");
            return;
        }

        long subtotal = 0;
        for (TransactionItem item : items) subtotal += item.getSubtotal();
        long total = subtotal >= 100000 ? subtotal - subtotal / 10 : subtotal;
        System.out.printf("Total after discount: Rp%,d%n", total);

        int method;
        do {
            method = readInt("Payment method (1 = cash, 2 = transfer): ");
            if (method != 1 && method != 2) System.out.println("Invalid payment method.");
        } while (method != 1 && method != 2);

        long paid;
        do {
            paid = readLong("Amount paid: ");
            if (paid < total) System.out.println("Insufficient payment.");
        } while (paid < total);

        try {
            Transaction transaction = new Transaction(items, method == 1 ? "Cash" : "Transfer", paid);
            transactions.add(transaction);
            transaction.printReceipt();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void dailyReport() {
        long revenue = 0;
        int count = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getDate().equals(LocalDate.now())) {
                revenue += transaction.getTotal();
                count++;
            }
        }
        System.out.println("Date: " + LocalDate.now());
        System.out.println("Transactions: " + count);
        System.out.printf("Revenue: Rp%,d%n", revenue);
    }

    private void lowStock() {
        boolean found = false;
        for (Product product : products) {
            if (product.getStock() < 10) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) System.out.println("No products with low stock.");
    }

    private void topProducts() {
        // Sort a copy so the product list keeps its original order.
        ArrayList<Product> sorted = new ArrayList<>(products);
        sorted.sort((a, b) -> Integer.compare(b.getUnitsSold(), a.getUnitsSold()));
        int count = 0;
        for (Product product : sorted) {
            if (product.getUnitsSold() == 0 || count == 3) break;
            System.out.println(product.getName() + " | Units sold: " + product.getUnitsSold());
            count++;
        }
        if (count == 0) System.out.println("No products sold yet.");
    }
}

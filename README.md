# Retail Store Management

A Java console application for a retail store. It includes product listing and search, sales with multiple products, cash and transfer payments, receipts, daily sales, low stock, and the three best-selling products.

## Run

Requires JDK 17 or later.

```sh
javac Product.java TransactionItem.java Transaction.java RetailStore.java RetailStoreTest.java
java RetailStore
```

## Design

- **Product**: `id` (int), `name` and `category` (String), `price` (long, rupiah), `stock` and `unitsSold` (int). Updates stock when sold.
- **TransactionItem**: `product` (Product), `quantity` (int). Calculates the item subtotal.
- **Transaction**: `date` (LocalDate), `items` (ArrayList), `paymentMethod` (String), `subtotal`, `discount` and `amountPaid` (long). Validates and completes a sale and prints the receipt.
- **RetailStore**: stores products and transactions in ArrayLists and handles console menus and input.

Prices use whole rupiah. A sale of at least Rp100,000 receives a 10% discount; this is an example policy because the assignment does not specify one. Transfer payments are recorded as paid in the console and are not connected to a bank. Stock and transactions are kept in memory and reset when the application exits.

## Testing

Run `java -ea RetailStoreTest` to check discounts, stock updates, insufficient payment and stock, invalid input, and the three best-selling products. Assertions must be enabled with `-ea`.

Manual checks:

1. Search for `food`: Rice and Bread appear; other categories do not.
2. Buy 7 Rice and pay Rp100,000: the receipt shows subtotal Rp105,000, discount Rp10,500, total Rp94,500, and change Rp5,500. Rice stock becomes 23.
3. Open the daily report: it shows one transaction and revenue Rp94,500.
4. Open low stock and top selling products: Soap and Batteries appear in low stock; Rice appears as the best seller.
5. Enter a non-number, an unknown product ID, or a quantity above stock: an error appears and the application continues.

Additional automated console scenario:

- Enter `abc` for the menu and product ID `99`: the program reports invalid input and an unknown product, then continues.
- Request 31 Rice when stock is 30: the program rejects the quantity. Add 5 Rice, 3 Bread, 2 Mineral Water, and 1 Soap; pay Rp120,000. The total after discount is Rp116,100 and Rice stock becomes 25.
- Select the best-selling products report: it shows Rice (5), Bread (3), and Mineral Water (2), in that order. Soap (1) is excluded from the top three.

Screenshots of the product list and search, transaction receipt, and reports are in the [screenshots](screenshots/) folder.

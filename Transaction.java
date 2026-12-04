import java.time.LocalDate;
import java.util.ArrayList;

public class Transaction {
    private final LocalDate date;
    private final ArrayList<TransactionItem> items;
    private final String paymentMethod;
    private final long subtotal;
    private final long discount;
    private final long amountPaid;

    public Transaction(ArrayList<TransactionItem> items, String paymentMethod, long amountPaid) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("A transaction must have at least one item.");
        }
        if (!paymentMethod.equals("Cash") && !paymentMethod.equals("Transfer")) {
            throw new IllegalArgumentException("Invalid payment method.");
        }

        long total = 0;
        for (TransactionItem item : items) {
            if (item.getQuantity() <= 0 || item.getQuantity() > item.getProduct().getStock()) {
                throw new IllegalArgumentException("Invalid quantity or insufficient stock.");
            }
            total += item.getSubtotal();
        }

        long discountAmount = total >= 100000 ? total / 10 : 0;
        if (amountPaid < total - discountAmount) {
            throw new IllegalArgumentException("Insufficient payment.");
        }

        this.date = LocalDate.now();
        this.items = new ArrayList<>(items);
        this.paymentMethod = paymentMethod;
        this.subtotal = total;
        this.discount = discountAmount;
        this.amountPaid = amountPaid;

        // Update stock only after payment and all items have been validated.
        for (TransactionItem item : items) {
            item.getProduct().sell(item.getQuantity());
        }
    }

    public LocalDate getDate() { return date; }
    public long getTotal() { return subtotal - discount; }

    public void printReceipt() {
        System.out.println("\n--- RECEIPT ---");
        System.out.println("Date: " + date);
        for (TransactionItem item : items) {
            System.out.printf("%s x%d = Rp%,d%n",
                    item.getProduct().getName(), item.getQuantity(), item.getSubtotal());
        }
        System.out.printf("Subtotal: Rp%,d%n", subtotal);
        System.out.printf("Discount: Rp%,d%n", discount);
        System.out.printf("Total: Rp%,d%n", getTotal());
        System.out.println("Payment: " + paymentMethod);
        System.out.printf("Paid: Rp%,d%n", amountPaid);
        System.out.printf("Change: Rp%,d%n", amountPaid - getTotal());
    }
}

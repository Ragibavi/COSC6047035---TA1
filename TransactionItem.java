public class TransactionItem {
    private final Product product;
    private int quantity;

    public TransactionItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public long getSubtotal() { return product.getPrice() * quantity; }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }
}

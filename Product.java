public class Product {
    private final int id;
    private final String name;
    private final String category;
    private final long price;
    private int stock;
    private int unitsSold;

    public Product(int id, String name, String category, long price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public long getPrice() { return price; }
    public int getStock() { return stock; }
    public int getUnitsSold() { return unitsSold; }

    public void sell(int quantity) {
        if (quantity <= 0 || quantity > stock) {
            throw new IllegalArgumentException("Invalid quantity or insufficient stock.");
        }
        stock -= quantity;
        unitsSold += quantity;
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %s | Rp%,d | Stock: %d",
                id, name, category, price, stock);
    }
}

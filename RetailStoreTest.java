import java.util.ArrayList;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class RetailStoreTest {
    public static void main(String[] args) {
        Product product = new Product(1, "Rice", "Food", 15000, 10);
        ArrayList<TransactionItem> items = new ArrayList<>();
        items.add(new TransactionItem(product, 7));

        try {
            new Transaction(items, "Cash", 1000);
            throw new AssertionError("Insufficient payment must fail.");
        } catch (IllegalArgumentException expected) {
            assert product.getStock() == 10;
        }

        Transaction transaction = new Transaction(items, "Cash", 100000);
        assert transaction.getTotal() == 94500;
        assert product.getStock() == 3;
        assert product.getUnitsSold() == 7;

        try {
            new Transaction(items, "Transfer", 100000);
            throw new AssertionError("Insufficient stock must fail.");
        } catch (IllegalArgumentException expected) {
            assert product.getStock() == 3;
        }
        testConsole();
        System.out.println("All tests passed.");
    }

    private static void testConsole() {
        String input = String.join("\n",
                "abc", "3", "99", "1", "31", "1", "5",
                "2", "3", "3", "2", "4", "1", "0", "1", "120000",
                "6", "1", "0") + "\n";
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            new RetailStore().run();
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }

        String result = output.toString(StandardCharsets.UTF_8);
        assert result.contains("Please enter a valid whole number.");
        assert result.contains("Product not found.");
        assert result.contains("Invalid quantity or insufficient stock.");
        assert result.contains("Total: Rp116,100");

        int rice = result.indexOf("Rice | Units sold: 5");
        int bread = result.indexOf("Bread | Units sold: 3");
        int water = result.indexOf("Mineral Water | Units sold: 2");
        assert rice >= 0 && rice < bread && bread < water;
        assert !result.contains("Soap | Units sold: 1");
        assert result.contains("1 | Rice | Food | Rp15,000 | Stock: 25");
    }

}

import java.util.LinkedHashMap;
import java.util.Map;


public class Cart {
    static class Product {
        final String name;
        final int price, stock;

        Product(String name, int price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }
    }

    static final Map<String, Product> CATALOG = Map.of(
        "P1", new Product("Tea", 50, 3),
        "P2", new Product("Soap", 25, 1));

    final Map<String, Integer> items = new LinkedHashMap<>();

    // Sets the quantity. 0 removes the item. Invalid requests change nothing.
    void setQuantity(String id, int qty) {
        Product p = CATALOG.get(id);
        if (p == null) throw new IllegalArgumentException("Unknown product: " + id);
        if (qty < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (qty > p.stock)
            throw new IllegalArgumentException("Only " + p.stock + " " + p.name + " in stock");
        if (qty == 0) items.remove(id);
        else items.put(id, qty);
    }

    // Adds to the existing quantity, so repeated adds cannot exceed stock.
    void add(String id, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Add quantity must be positive");
        long newQty = (long) items.getOrDefault(id, 0) + qty;
        setQuantity(id, (int) Math.min(newQty, Integer.MAX_VALUE));
    }

    int total() {
        int sum = 0;
        for (Map.Entry<String, Integer> e : items.entrySet())
            sum += CATALOG.get(e.getKey()).price * e.getValue();
        return sum;
    }

    void show() {
        items.forEach((id, qty) -> {
            Product p = CATALOG.get(id);
            System.out.println("  " + p.name + " x " + qty + " = INR " + p.price * qty);
        });
        System.out.println("  Draft total: INR " + total());
    }

    static void demo() {
        Cart cart = new Cart();
        System.out.println("1) Add 2 Tea and 1 Soap");
        cart.add("P1", 2);
        cart.add("P2", 1);
        cart.show();

        System.out.println("2) Try to add 2 more Tea");
        try {
            cart.add("P1", 2);
        } catch (IllegalArgumentException ex) {
            System.out.println("  Rejected: " + ex.getMessage());
        }
        cart.show();

        System.out.println("3) Change Soap quantity to 0");
        cart.setQuantity("P2", 0);
        cart.show();
    }

    static Cart sample() {
        Cart cart = new Cart();
        cart.add("P1", 2);
        cart.add("P2", 1);
        return cart;
    }

    static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + name);
    }

    static void runTests() {
        check("draft total is 125", sample().total() == 125);

        Cart c = sample();
        Map<String, Integer> before = new LinkedHashMap<>(c.items);
        boolean rejected = false;
        try {
            c.add("P1", 2);
        } catch (IllegalArgumentException ex) {
            rejected = true;
        }
        check("over-stock rejected, cart unchanged", rejected && c.items.equals(before));

        Cart d = sample();
        d.setQuantity("P2", 0);
        check("zero quantity removes item", !d.items.containsKey("P2") && d.total() == 100);
    }

    public static void main(String[] args) {
        demo();
        System.out.println("\nTests:");
        runTests();
    }
}

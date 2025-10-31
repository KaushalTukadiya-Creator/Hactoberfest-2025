import java.util.*;

// ====== Product Base Class ======
abstract class Product {
    private int id;
    private String name;
    private double price;
    private int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) { this.stock -= qty; }

    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("[%d] %s (%s) - ₹%.2f | Stock: %d", id, name, getCategory(), price, stock);
    }
}

// ====== Electronics Subclass ======
class Electronics extends Product {
    private int warranty; // months

    public Electronics(int id, String name, double price, int stock, int warranty) {
        super(id, name, price, stock);
        this.warranty = warranty;
    }

    @Override
    public String getCategory() { return "Electronics"; }

    public int getWarranty() { return warranty; }
}

// ====== Clothing Subclass ======
class Clothing extends Product {
    private String size;

    public Clothing(int id, String name, double price, int stock, String size) {
        super(id, name, price, stock);
        this.size = size;
    }

    @Override
    public String getCategory() { return "Clothing"; }

    public String getSize() { return size; }
}

// ====== Cart Class ======
class Cart {
    private Map<Product, Integer> items = new LinkedHashMap<>();

    public void addItem(Product p, int qty) {
        if (p.getStock() < qty) {
            System.out.println("⚠️  Not enough stock available!");
            return;
        }
        items.put(p, items.getOrDefault(p, 0) + qty);
        p.reduceStock(qty);
        System.out.println("✅ Added to cart: " + p.getName() + " x" + qty);
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("🛒 Cart is empty!");
            return;
        }
        System.out.println("\n--- CART ITEMS ---");
        double total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double line = p.getPrice() * qty;
            total += line;
            System.out.printf("%s x%d = ₹%.2f%n", p.getName(), qty, line);
        }
        System.out.println("-----------------------");
        System.out.printf("Total: ₹%.2f%n", total);
    }

    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty! Add items first.");
            return;
        }
        showCart();
        System.out.println("🎉 Checkout successful! Thank you for shopping with Mini Amazon!");
        items.clear();
    }
}

// ====== Store Service ======
class AmazonStore {
    private List<Product> catalog = new ArrayList<>();
    private Cart cart = new Cart();

    public AmazonStore() {
        catalog.add(new Electronics(1, "iPhone 15", 89999, 5, 24));
        catalog.add(new Electronics(2, "MacBook Air M3", 119999, 3, 12));
        catalog.add(new Clothing(3, "Nike Hoodie", 3499, 10, "L"));
        catalog.add(new Clothing(4, "Levi’s Jeans", 2999, 8, "M"));
    }

    public void showProducts() {
        System.out.println("\n=== PRODUCT CATALOG ===");
        for (Product p : catalog) {
            System.out.println(p);
        }
    }

    public void handleUser() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n🛍️  MINI AMAZON MENU");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> showProducts();
                case 2 -> {
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    Product selected = catalog.stream()
                            .filter(p -> p.getId() == id)
                            .findFirst()
                            .orElse(null);
                    if (selected != null)
                        cart.addItem(selected, qty);
                    else
                        System.out.println("❌ Product not found!");
                }
                case 3 -> cart.showCart();
                case 4 -> cart.checkout();
                case 0 -> System.out.println("👋 Exiting Mini Amazon. Goodbye!");
                default -> System.out.println("❌ Invalid option, try again.");
            }
        } while (choice != 0);
        sc.close();
    }
}

// ====== Main Entry Point ======
public class Main {
    public static void main(String[] args) {
        System.out.println(\"Welcome to 🛒 Mini Amazon Java Edition!\");
        AmazonStore store = new AmazonStore();
        store.handleUser();
    }
}

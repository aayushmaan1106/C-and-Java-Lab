import java.util.HashMap;
import java.util.Map;

// Problem 10: E-Commerce Shopping Cart
public class Problem10 {

    static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId()       { return id; }
        public String getName()  { return name; }
        public double getPrice() { return price; }
    }

    static class CartItem {
        private Product product;
        private int quantity;

        public CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity()    { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getAmount()   { return product.getPrice() * quantity; }
    }

    static class ShoppingCart {
        private HashMap<Integer, CartItem> items = new HashMap<>();

        public void addProduct(Product p, int qty) {
            if (qty <= 0) {
                System.out.println("Invalid quantity: " + qty);
                return;
            }
            CartItem existing = items.get(p.getId());
            if (existing != null) {
                existing.setQuantity(existing.getQuantity() + qty);   // increase quantity
            } else {
                items.put(p.getId(), new CartItem(p, qty));
            }
        }

        public void updateQuantity(int productId, int qty) {
            CartItem item = items.get(productId);
            if (item == null) {
                System.out.println("Product " + productId + " is not in the cart.");
            } else if (qty <= 0) {
                System.out.println("Invalid quantity: " + qty);
            } else {
                item.setQuantity(qty);
            }
        }

        public void removeProduct(int productId) {
            if (items.remove(productId) == null) {
                System.out.println("Product " + productId + " is not in the cart.");
            }
        }

        public double calculateSubtotal() {
            double total = 0;
            for (CartItem item : items.values()) total += item.getAmount();
            return total;
        }

        private int discountPercent(double subtotal) {
            if (subtotal >= 5000) return 10;
            if (subtotal >= 1000) return 5;
            return 0;
        }

        public void displayCart() {
            if (items.isEmpty()) {
                System.out.println("Cart is empty.");
                return;
            }
            System.out.printf("%-12s %-10s %s%n", "Product", "Quantity", "Amount");
            for (Map.Entry<Integer, CartItem> e : items.entrySet()) {
                CartItem c = e.getValue();
                System.out.printf("%-12s %-10d %.2f%n", c.getProduct().getName(), c.getQuantity(), c.getAmount());
            }
            System.out.println("----------------------------------");

            double subtotal = calculateSubtotal();
            int pct = discountPercent(subtotal);
            double discount = subtotal * pct / 100.0;

            System.out.printf("Subtotal: %.2f%n", subtotal);
            System.out.printf("Discount (%d%%): %.2f%n", pct, discount);
            System.out.printf("Final Amount: %.2f%n", subtotal - discount);
        }
    }

    public static void main(String[] args) {
        Product keyboard = new Product(1, "Keyboard", 800);
        Product mouse = new Product(2, "Mouse", 700);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(keyboard, 1);
        cart.addProduct(keyboard, 1);   // already present: quantity becomes 2
        cart.addProduct(mouse, 1);
        cart.addProduct(mouse, 0);      // invalid quantity, rejected

        cart.displayCart();
    }
}

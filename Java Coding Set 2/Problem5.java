import java.util.HashMap;

// Problem 5: Product Catalogue Using HashMap
public class Problem5 {

    static class Product {
        private int id;
        private String name;
        private double price;
        private int quantity;

        public Product(int id, String name, double price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public int getId() { return id; }
        public void setPrice(double price) { this.price = price; }

        @Override
        public String toString() {
            return "ID: " + id + " | " + name + " | Price: " + price + " | Qty: " + quantity;
        }
    }

    static class Catalogue {
        private HashMap<Integer, Product> products = new HashMap<>();

        public void addProduct(Product p) {
            if (products.containsKey(p.getId())) {
                System.out.println("Product ID " + p.getId() + " already exists. Not added.");
                return;
            }
            products.put(p.getId(), p);
            System.out.println("Added product ID " + p.getId());
        }

        public Product searchProduct(int id) {
            return products.get(id);
        }

        public void updatePrice(int id, double newPrice) {
            Product p = products.get(id);
            if (p == null) {
                System.out.println("Update failed: product " + id + " not found.");
                return;
            }
            p.setPrice(newPrice);
            System.out.println("Price updated for product " + id);
        }

        public void removeProduct(int id) {
            if (products.remove(id) == null) {
                System.out.println("Remove failed: product " + id + " not found.");
            } else {
                System.out.println("Removed product " + id);
            }
        }

        public void displayAll() {
            for (Product p : products.values()) System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();

        catalogue.addProduct(new Product(1, "Keyboard", 800, 25));
        catalogue.addProduct(new Product(2, "Mouse", 700, 40));
        catalogue.addProduct(new Product(3, "Monitor", 9500, 10));
        catalogue.addProduct(new Product(2, "Duplicate Mouse", 650, 5));   // rejected

        System.out.println("\nSearch ID 3: " + catalogue.searchProduct(3));

        catalogue.updatePrice(3, 9000);
        catalogue.removeProduct(1);

        System.out.println("\nAll products:");
        catalogue.displayAll();

        /*
         * Challenge: Why is HashMap better than ArrayList for searching by ID?
         *
         * - HashMap uses the key's hash code to jump straight to the right bucket,
         *   so get(id) / containsKey(id) take O(1) time on average, however many
         *   products there are.
         * - An ArrayList has no link between an ID and a position, so the search has
         *   to check elements one by one (linear search), which is O(n). With a
         *   million products that could mean a million comparisons.
         * - HashMap also gives duplicate-ID detection for free, since keys are unique.
         */
    }
}

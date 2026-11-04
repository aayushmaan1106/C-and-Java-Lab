import java.util.ArrayList;

// Problem 4: Library Book Inventory Using ArrayList
public class Problem4 {

    static class Book {
        private String isbn;
        private String title;
        private String author;
        private double price;

        public Book(String isbn, String title, String author, double price) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String getIsbn() { return isbn; }

        @Override
        public String toString() {
            return "ISBN: " + isbn + " | Title: " + title + " | Author: " + author + " | Price: " + price;
        }
    }

    static class Library {
        private ArrayList<Book> books = new ArrayList<>();

        public boolean addBook(Book b) {
            if (searchByIsbn(b.getIsbn()) != null) {
                System.out.println("Cannot add: ISBN " + b.getIsbn() + " already exists.");
                return false;
            }
            books.add(b);
            System.out.println("Added: " + b.getIsbn());
            return true;
        }

        public Book searchByIsbn(String isbn) {
            for (Book b : books) {
                if (b.getIsbn().equals(isbn)) return b;
            }
            return null;
        }

        public boolean removeByIsbn(String isbn) {
            Book b = searchByIsbn(isbn);
            if (b == null) {
                System.out.println("Remove failed: ISBN " + isbn + " not found.");
                return false;
            }
            books.remove(b);
            System.out.println("Removed: " + isbn);
            return true;
        }

        public void displayAll() {
            if (books.isEmpty()) {
                System.out.println("No books in the library.");
                return;
            }
            for (Book b : books) System.out.println(b);
        }
    }

    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book("B101", "Java Basics", "James Gosling", 450));
        lib.addBook(new Book("B102", "Data Structures", "Mark Weiss", 600));
        lib.addBook(new Book("B103", "Algorithms", "Robert Sedgewick", 750));
        lib.addBook(new Book("B102", "Duplicate Book", "Someone", 100));   // rejected

        System.out.println("\nSearching ISBN B102:");
        Book found = lib.searchByIsbn("B102");
        System.out.println(found != null ? found : "Not found");

        System.out.println();
        lib.removeByIsbn("B101");

        System.out.println("\nRemaining books:");
        lib.displayAll();
    }
}

import java.util.ArrayList;

public class c4 {
    public static void main(String[] args) {
        System.out.println("--- Integer Stack ---");
        Stack<Integer> numbers = new Stack<>();
        numbers.push(10);
        numbers.push(20);
        numbers.push(30);
        System.out.println("Top element: " + numbers.peek());
        System.out.println("Popped: " + numbers.pop());
        System.out.println("Popped: " + numbers.pop());
        System.out.println("Popped: " + numbers.pop());
        numbers.pop();

        System.out.println("\n--- String Stack ---");
        Stack<String> words = new Stack<>();
        words.push("Java");
        words.push("Python");
        System.out.println("Top element: " + words.peek());
        System.out.println("Popped: " + words.pop());
        System.out.println("Is empty? " + words.isEmpty());
    }
}

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    void push(T item) {
        items.add(item);
        System.out.println("Pushed: " + item);
    }

    T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to peek.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }
}

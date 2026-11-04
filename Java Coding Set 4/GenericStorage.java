class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class GenericStorage {
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<>(42);
        Box<String> stringBox = new Box<>("Java");
        Box<Double> doubleBox = new Box<>(3.14);

        System.out.println("Integer: " + integerBox.getValue());
        System.out.println("String: " + stringBox.getValue());
        System.out.println("Double: " + doubleBox.getValue());

        stringBox.setValue("Generics");
        System.out.println("Updated string: " + stringBox.getValue());
    }
}

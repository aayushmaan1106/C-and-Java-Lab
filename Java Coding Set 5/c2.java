public class c2 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        Box<String> strBox = new Box<>();
        Box<Double> dblBox = new Box<>();

        intBox.setValue(100);
        strBox.setValue("Hello Java");
        dblBox.setValue(99.99);

        System.out.println("Integer value: " + intBox.getValue());
        System.out.println("String value : " + strBox.getValue());
        System.out.println("Double value : " + dblBox.getValue());
    }
}

class Box<T> {
    private T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

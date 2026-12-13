public class c1 {
    public static void main(String[] args) {
        System.out.println("Integer values: 20 and 5");
        new Calculator<Integer>(20, 5).showAll();

        System.out.println("\nDouble values: 15.5 and 2.5");
        new Calculator<Double>(15.5, 2.5).showAll();

        System.out.println("\nDivision by zero: 10 and 0");
        new Calculator<Integer>(10, 0).showAll();
    }
}

class Calculator<T extends Number> {
    private T a, b;

    Calculator(T a, T b) {
        this.a = a;
        this.b = b;
    }

    void showAll() {
        double x = a.doubleValue();
        double y = b.doubleValue();
        System.out.println("Addition       = " + (x + y));
        System.out.println("Subtraction    = " + (x - y));
        System.out.println("Multiplication = " + (x * y));
        if (y == 0) {
            System.out.println("Division       = Error: cannot divide by zero");
        } else {
            System.out.println("Division       = " + (x / y));
        }
    }
}

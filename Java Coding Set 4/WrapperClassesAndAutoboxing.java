import java.util.ArrayList;
import java.util.List;

public class WrapperClassesAndAutoboxing {
    public static void main(String[] args) {
        int primitiveValue = 25;
        Integer boxedValue = primitiveValue;
        int unboxedValue = boxedValue;

        System.out.println("Primitive: " + primitiveValue);
        System.out.println("Boxed: " + boxedValue);
        System.out.println("Unboxed: " + unboxedValue);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        double average = (double) sum / numbers.size();

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Parsed integer: " + Integer.parseInt("123"));
        System.out.println("Parsed double: " + Double.parseDouble("45.67"));
        System.out.println("Integer as string: " + Integer.toString(789));
    }
}

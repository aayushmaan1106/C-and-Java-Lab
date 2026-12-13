public class c3 {
    static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max of 10, 45, 30           : " + findMax(10, 45, 30));
        System.out.println("Max of 5.5, 2.3, 9.8        : " + findMax(5.5, 2.3, 9.8));
        System.out.println("Max of Apple, Mango, Banana : " + findMax("Apple", "Mango", "Banana"));
    }
}

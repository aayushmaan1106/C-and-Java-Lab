// Set 3 - Problem 2: Method Overloading with Type Promotion and Ambiguity
public class Set3_Problem02 {

    static class Calculator {
        public void calculate(int a, int b) {
            System.out.println("  -> calculate(int, int): " + (a + b));
        }
        public void calculate(double a, double b) {
            System.out.println("  -> calculate(double, double): " + (a + b));
        }
        public void calculate(long a, long b) {
            System.out.println("  -> calculate(long, long): " + (a + b));
        }
        public void calculate(int a, double b) {
            System.out.println("  -> calculate(int, double): " + (a + b));
        }
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("calculate(10, 20)       [int, int]");
        c.calculate(10, 20);                    // exact match: (int, int)

        System.out.println("calculate(10L, 20L)     [long, long]");
        c.calculate(10L, 20L);                  // exact match: (long, long)

        System.out.println("calculate(1.5, 2.5)     [double, double]");
        c.calculate(1.5, 2.5);                  // exact match: (double, double)

        System.out.println("calculate(10, 2.5)      [int, double]");
        c.calculate(10, 2.5);                   // exact match: (int, double)

        System.out.println("calculate(10, 20.5f)    [int, float]");
        c.calculate(10, 20.5f);                 // float -> double: (int, double) wins

        System.out.println("calculate(10L, 20)      [long, int]");
        c.calculate(10L, 20);                   // int -> long: (long, long) wins

        System.out.println("calculate(1.5f, 2)      [float, int]");
        c.calculate(1.5f, 2);                   // float -> double, int -> double: (double, double)

        System.out.println("calculate('a', 'b')     [char, char]");
        c.calculate('a', 'b');                  // char -> int: (int, int)

        // ---------- The ambiguous call ----------
        // c.calculate(10, 20L);   // COMPILE ERROR: reference to calculate is ambiguous
        //
        // Applicable overloads (by widening only):
        //   (long, long)    : 10 -> long,   20L exact
        //   (double, double): 10 -> double, 20L -> double
        //   (int, double)   : 10 exact,     20L -> double
        // (long, long) beats (double, double), and (int, double) beats (double, double),
        // but (long, long) and (int, double) are not comparable: neither is more specific
        // in BOTH parameters. The compiler therefore reports an ambiguity.
        //
        // Fix: make the intent explicit with a cast.
        System.out.println("calculate((long) 10, 20L)  [explicit cast]");
        c.calculate((long) 10, 20L);

        System.out.println("calculate(10, (double) 20L) [explicit cast]");
        c.calculate(10, (double) 20L);

        /*
         * Summary of predictions:
         *   calculate(10, 20L)   -> compile-time ambiguity error (see above)
         *   calculate(10, 20.5f) -> (int, double)
         *   calculate(10, 20)    -> (int, int)
         *
         * Rule order: 1) exact match, 2) widening (type promotion), 3) boxing, 4) varargs.
         * If several overloads apply in the same phase, the most specific one is picked;
         * if none is strictly more specific, the call is ambiguous and does not compile.
         */
    }
}

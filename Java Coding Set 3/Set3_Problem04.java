// Set 3 - Problem 4: Overloading vs Overriding - Predict the Output
public class Set3_Problem04 {

    static class A {
        void show(Object x) {
            System.out.println("A-Object");
        }
    }

    static class B extends A {
        @Override
        void show(Object x) {
            System.out.println("B-Object");
        }

        void show(String x) {          // overload, NOT an override
            System.out.println("B-String");
        }
    }

    public static void main(String[] args) {
        A a = new B();

        String s = "hello";
        Object o = "hello";            // refers to a String, but declared as Object

        a.show(s);      // B-Object
        a.show(o);      // B-Object
        a.show(null);   // B-Object

        System.out.println("\nSame calls through a B reference:");
        B b = new B();
        b.show(s);                     // B-String  (most specific overload)
        b.show(o);                     // B-Object  (static type of o is Object)
        b.show(null);                  // B-String  (String is more specific than Object)

        /*
         * Explanation
         * 1) Compile time (overload resolution): the compiler looks only at the declared type
         *    of the reference ('a' is type A) and the declared types of the arguments.
         *    Class A has just one method, show(Object), so that signature is chosen for all
         *    three calls on 'a'. B.show(String) is invisible through an A reference.
         *
         * 2) Run time (dynamic dispatch): the JVM then looks at the actual object ('a' holds
         *    a B) and runs B's override of show(Object), printing "B-Object".
         *
         * With a B reference, B has two candidates. show(String) is chosen for a String
         * argument and for null because String is more specific than Object. For 'o' the
         * static type is Object, so show(Object) is chosen even though it holds a String.
         */
    }
}

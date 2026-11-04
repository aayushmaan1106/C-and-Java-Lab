// Set 3 - Problem 7: Covariant Return Types in Overriding
public class Set3_Problem07 {

    static class Animal {
        public Animal reproduce() {
            System.out.println("Animal reproduces...");
            return new Animal();
        }

        // Overloaded methods (different parameter types)
        public void eat(String food) {
            System.out.println("Animal eats " + food);
        }
        public void eat(int quantity) {
            System.out.println("Animal eats " + quantity + " portions");
        }
    }

    static class Dog extends Animal {
        @Override
        public Dog reproduce() {                 // covariant return type: Dog is-a Animal
            System.out.println("Dog gives birth to a puppy...");
            return new Dog();
        }

        public void bark() {
            System.out.println("Woof!");
        }
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        Dog d = new Dog();

        // Through an Animal reference: static return type is Animal, real method is Dog's
        Animal child1 = a.reproduce();
        System.out.println("child1 is a Dog? " + (child1 instanceof Dog));

        // Through a Dog reference: return type is Dog, so no cast is needed to call bark()
        Dog child2 = d.reproduce();
        child2.bark();

        // Overloaded methods
        d.eat("bones");
        d.eat(3);

        /*
         * Challenge: why can't overloads differ only by return type, while an override
         * may return a more specific type?
         *
         * Overloading is resolved at compile time from the method NAME and PARAMETER
         * TYPES. A call like  x.eat("a");  does not say what return type you expect, and
         * often the result is ignored. If two methods differed only in return type, the
         * compiler could not tell which one the call means, so it is a compile error.
         *
         * Overriding replaces the SAME signature in a subclass. Because Dog.reproduce()
         * returns a Dog, which is an Animal, any code that expects Animal from
         * Animal.reproduce() still works (substitutability). The more specific type is a
         * bonus for callers holding a Dog reference.
         */
    }
}

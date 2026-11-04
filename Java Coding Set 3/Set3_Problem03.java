// Set 3 - Problem 3: Overriding with super and Runtime Polymorphism
public class Set3_Problem03 {

    static class Vehicle {
        protected double ratePerDay = 1000;

        public double calculateRent(int days) {
            return ratePerDay * days;
        }
    }

    static class Car extends Vehicle {
        @Override
        public double calculateRent(int days) {
            double base = super.calculateRent(days);   // reuse parent calculation
            double insurance = 0.10 * base;            // 10% insurance
            return base + insurance;
        }
    }

    static class LuxuryCar extends Car {
        @Override
        public double calculateRent(int days) {
            double carRent = super.calculateRent(days);   // base + insurance from Car
            double chauffeur = 500 * days;                // chauffeur charge per day
            return carRent + chauffeur;
        }
    }

    public static void main(String[] args) {
        // Challenge: array of Vehicle references holding different objects
        Vehicle[] vehicles = { new Vehicle(), new Car(), new LuxuryCar() };
        String[] labels = { "Vehicle", "Car", "LuxuryCar" };
        int days = 3;

        for (int i = 0; i < vehicles.length; i++) {
            // The overridden method runs according to the real object type (runtime polymorphism)
            System.out.printf("%-10s rent for %d days: %.2f%n", labels[i], days, vehicles[i].calculateRent(days));
        }
    }
}

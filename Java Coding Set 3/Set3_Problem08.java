import java.util.Arrays;

// Set 3 - Problem 8: Shape Hierarchy with Overloaded Constructors and Methods
public class Set3_Problem08 {

    static abstract class Shape {
        protected String name;

        public Shape(String name) {
            this.name = name;
        }

        public abstract double area();
        public abstract double perimeter();

        // Overloaded comparison: shape vs shape, and shape vs number.
        // Works for any combination of shapes because it only uses area().
        public int compareArea(Shape other) {
            return Double.compare(this.area(), other.area());
        }

        public int compareArea(double otherArea) {
            return Double.compare(this.area(), otherArea);
        }

        public String getName() { return name; }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            super("Circle");
            this.radius = radius;
        }

        // Centre (x1, y1) and a point (x2, y2) on the circle
        public Circle(double x1, double y1, double x2, double y2) {
            super("Circle");
            this.radius = Math.hypot(x2 - x1, y2 - y1);
        }

        @Override public double area()      { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2 * Math.PI * radius; }
    }

    static class Rectangle extends Shape {
        private double length, width;

        public Rectangle(double length, double width) {
            super("Rectangle");
            this.length = length;
            this.width = width;
        }

        // Square
        public Rectangle(double side) {
            this(side, side);
        }

        @Override public double area()      { return length * width; }
        @Override public double perimeter() { return 2 * (length + width); }
    }

    static class Triangle extends Shape {
        private double a, b, c;

        // Three sides
        public Triangle(double a, double b, double c) {
            super("Triangle");
            if (a + b <= c || a + c <= b || b + c <= a)
                throw new IllegalArgumentException("Invalid triangle sides");
            this.a = a;
            this.b = b;
            this.c = c;
        }

        // Right-angled triangle from its two legs
        public Triangle(double base, double height) {
            this(base, height, Math.hypot(base, height));
        }

        @Override
        public double area() {                  // Heron's formula
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        @Override public double perimeter() { return a + b + c; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 4, 5),
            new Rectangle(7),                  // square
            new Triangle(6, 8),                // right triangle
            new Circle(0, 0, 3, 4)             // radius 5 from two points
        };

        // Sort in descending order of area
        Arrays.sort(shapes, (s1, s2) -> Double.compare(s2.area(), s1.area()));

        System.out.println("Shapes in descending order of area:");
        for (Shape s : shapes) {
            System.out.printf("  %-10s area = %8.2f   perimeter = %7.2f%n",
                    s.getName(), s.area(), s.perimeter());
        }

        Shape big = shapes[0];
        Shape small = shapes[shapes.length - 1];
        System.out.println("\ncompareArea(shape): " + big.getName() + " vs " + small.getName()
                + " -> " + big.compareArea(small));
        System.out.println("compareArea(double): " + small.getName() + " vs 50.0 -> " + small.compareArea(50.0));
    }
}

interface Drawable {
    void draw();
}

abstract class Shape {
    public abstract double calculateArea();

    public void display() {
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

class Circle extends Shape implements Drawable {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape implements Drawable {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
}

public class ShapeCalculation {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(5), new Rectangle(4, 6)};
        for (Shape shape : shapes) {
            ((Drawable) shape).draw();
            shape.display();
        }
    }
}

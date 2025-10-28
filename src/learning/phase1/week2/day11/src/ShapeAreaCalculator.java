package learning.phase1.week2.day11.src;

/**
 * Uses an abstract Shape class to compute area for multiple shapes.
 */
public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 3);
        Shape circle = new Circle(4);

        printArea(rectangle);
        printArea(circle);
    }

    private static void printArea(Shape shape) {
        System.out.println(shape.name() + " area = " + shape.area());
    }
}

abstract class Shape {
    abstract double area();

    String name() {
        return getClass().getSimpleName();
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

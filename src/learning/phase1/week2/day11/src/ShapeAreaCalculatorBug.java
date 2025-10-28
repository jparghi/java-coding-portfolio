package learning.phase1.week2.day11.src;

/**
 * Buggy shape hierarchy calling area from the abstract constructor.
 */
public class ShapeAreaCalculatorBug {
    public static void main(String[] args) {
        ShapeBug rectangle = new RectangleBug(5, 3);
        System.out.println("Area = " + rectangle.area());
    }
}

abstract class ShapeBug {
    ShapeBug() {
        System.out.println("Initializing shape with area: " + area());
    }

    abstract double area();
}

class RectangleBug extends ShapeBug {
    private final double length;
    private final double width;

    RectangleBug(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

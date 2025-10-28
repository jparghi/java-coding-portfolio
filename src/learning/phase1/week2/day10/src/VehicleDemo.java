package learning.phase1.week2.day10.src;

/**
 * Demonstrates inheritance by overriding a describe method in a subclass.
 */
public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Generic Vehicle");
        Vehicle car = new Car("Sedan", 5);

        System.out.println(vehicle.describe());
        System.out.println(car.describe());
    }
}

class Vehicle {
    private final String name;

    Vehicle(String name) {
        this.name = name;
    }

    String describe() {
        return "Vehicle: " + name;
    }
}

class Car extends Vehicle {
    private final int seats;

    Car(String name, int seats) {
        super(name);
        this.seats = seats;
    }

    @Override
    String describe() {
        return super.describe() + " with " + seats + " seats";
    }
}

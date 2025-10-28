package learning.phase1.week2.day10.src;

/**
 * Buggy vehicle demo where the subclass never calls the superclass constructor.
 */
public class VehicleDemoBug {
    public static void main(String[] args) {
        VehicleBug car = new VehicleBug("Sedan", 5);
        System.out.println(car.describe());
    }
}

class VehicleBase {
    private final String name;

    VehicleBase(String name) {
        this.name = name;
    }

    String describe() {
        return "Vehicle: " + name;
    }
}

class VehicleBug extends VehicleBase {
    private final int seats;

    VehicleBug(String name, int seats) {
        super(null);
        this.seats = seats;
    }

    @Override
    String describe() {
        return super.describe() + " with " + seats + " seats";
    }
}

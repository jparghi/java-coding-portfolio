package learning.phase1.week2.day10.src;

/**
 * Buggy manager calculation multiplies salary by bonus rate only.
 */
public class EmployeeHierarchyBug {
    public static void main(String[] args) {
        EmployeeBug employee = new EmployeeBug("Jordan", 50000);
        EmployeeBug manager = new ManagerBug("Priya", 70000, 0.15);

        System.out.println(employee.getDetails() + " pay: " + employee.calculatePay());
        System.out.println(manager.getDetails() + " pay: " + manager.calculatePay());
    }
}

class EmployeeBug {
    private final String name;
    private final double salary;

    EmployeeBug(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getDetails() {
        return "Employee " + name;
    }

    double calculatePay() {
        return salary;
    }
}

class ManagerBug extends EmployeeBug {
    private final double bonusRate;

    ManagerBug(String name, double salary, double bonusRate) {
        super(name, salary);
        this.bonusRate = bonusRate;
    }

    @Override
    double calculatePay() {
        return super.calculatePay() * bonusRate;
    }
}

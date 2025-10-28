package learning.phase1.week2.day10.src;

/**
 * Demonstrates calling superclass constructors and overriding methods.
 */
public class EmployeeHierarchy {
    public static void main(String[] args) {
        Employee employee = new Employee("Jordan", 50000);
        Employee manager = new Manager("Priya", 70000, 0.15);

        printCompensation(employee);
        printCompensation(manager);
    }

    private static void printCompensation(Employee employee) {
        System.out.println(employee.getDetails() + " yearly pay: " + employee.calculatePay());
    }
}

class Employee {
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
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

class Manager extends Employee {
    private final double bonusRate;

    Manager(String name, double salary, double bonusRate) {
        super(name, salary);
        this.bonusRate = bonusRate;
    }

    @Override
    double calculatePay() {
        return super.calculatePay() * (1 + bonusRate);
    }
}

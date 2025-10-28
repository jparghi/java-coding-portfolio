# 🐣 Day 10 – OOP II (Inheritance & Polymorphism)

Let’s build hierarchies! Today focuses on extending classes, using `super`, and leveraging polymorphism to write flexible code.

---

## 🎯 Learning Goals

- ✅ Create subclasses using `extends`
- ✅ Invoke superclass constructors and methods with `super`
- ✅ Override methods to provide specialized behavior
- ✅ Use polymorphism to treat objects via their parent type

---

## 📘 Concept Review / Explanation

| Concept | Key Idea | Pitfall |
| ------- | -------- | ------- |
| **Inheritance** | Share common state/behavior from base class | Creating deep, unnecessary hierarchies |
| **`super` keyword** | Access parent constructor or methods | Forgetting to call super constructor |
| **Overriding** | Subclass redefines parent method | Changing signature accidentally |
| **Polymorphism** | Parent references point to child objects | Expecting child-only methods without casting |

🌳 **Design Tip:** Model “is-a” relationships only when true in domain.

---

## 💻 Working Example Programs

Working files reside in `src/` under package `learning.phase1.week2.day10`.

### ✅ 1️⃣ VehicleDemo.java – Overriding `describe()`

```java
package learning.phase1.week2.day10.src;

public class VehicleDemo {
    /**
     * Shows how subclasses override behavior from a base class.
     */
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
```

### ✅ 2️⃣ EmployeeHierarchy.java – Using `super`

```java
package learning.phase1.week2.day10.src;

public class EmployeeHierarchy {
    /**
     * Demonstrates superclass constructor invocation and bonus calculation.
     */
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
```

### ✅ 3️⃣ PolymorphismShowcase.java – Array of Base Type

```java
package learning.phase1.week2.day10.src;

public class PolymorphismShowcase {
    /**
     * Stores animals in an array of the base type and invokes overridden sounds.
     */
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat(), new Animal()};

        for (Animal animal : animals) {
            System.out.println(animal.makeSound());
        }
    }
}

class Animal {
    String makeSound() {
        return "Some generic sound";
    }
}

class Dog extends Animal {
    @Override
    String makeSound() {
        return "Woof";
    }
}

class Cat extends Animal {
    @Override
    String makeSound() {
        return "Meow";
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **VehicleDemoBug.java** – Subclass constructor forgets `super(name)`, leaving base state empty.
2. **EmployeeHierarchyBug.java** – `calculatePay()` in `ManagerBug` multiplies by `bonusRate` instead of adding it.

Check constructor chains and override math carefully.

---

## 🧠 Practice Challenges

- 🚗 Add a `Truck` class with payload capacity and override `describe()`.
- 🧑‍🏫 Create a `Teacher` subclass with subject specialization and extra pay.
- 🐾 Implement `speak()` for multiple animal subclasses and call via `Animal` references.

---

## 🧘 Reflection Questions

- When does inheritance become harmful compared to composition?
- How does polymorphism simplify client code?
- Which override today made you rethink method signatures?

---

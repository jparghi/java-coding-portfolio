package learning.phase1.week2.day10.src;

/**
 * Stores different animals in an array of the base type to demonstrate polymorphism.
 */
public class PolymorphismShowcase {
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

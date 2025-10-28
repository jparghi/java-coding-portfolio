package learning.phase1.week2.day9.src;

/**
 * Demonstrates creating a Student object and accessing its data via methods.
 */
public class StudentApp {
    public static void main(String[] args) {
        Student student = new Student("Alex Morgan", "S102", 8.7);
        System.out.println(student.getDisplayName());
        System.out.println("CGPA: " + student.getCgpa());
    }
}

class Student {
    private final String name;
    private final String id;
    private final double cgpa;

    Student(String name, String id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    String getDisplayName() {
        return name + " (" + id + ")";
    }

    double getCgpa() {
        return cgpa;
    }
}

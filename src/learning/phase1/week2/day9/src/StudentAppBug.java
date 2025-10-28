package learning.phase1.week2.day9.src;

/**
 * Buggy student app that forgets to assign the id in the constructor.
 */
public class StudentAppBug {
    public static void main(String[] args) {
        StudentBug student = new StudentBug("Alex Morgan", "S102", 8.7);
        System.out.println(student.getDisplayName());
    }
}

class StudentBug {
    private final String name;
    private final String id;
    private final double cgpa;

    StudentBug(String name, String id, double cgpa) {
        this.name = name;
        this.id = null;
        this.cgpa = cgpa;
    }

    String getDisplayName() {
        return name + " (" + id + ")";
    }
}

package learning.phase1.week4.day16.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Buggy version of the mini project lacking exit logic and validation.
 */
public class MiniProjectAppBug {
    private final List<TaskBug> tasks = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new MiniProjectAppBug().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> addTask();
                case "2" -> listTasks();
                case "3" -> completeTask();
                case "4" -> deleteTask();
                case "5" -> System.out.println("Goodbye");
                default -> System.out.println("Unknown option");
            }
        }
    }

    private void printMenu() {
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Complete task");
        System.out.println("4. Delete task");
        System.out.println("5. Exit");
        System.out.print("Choice: ");
    }

    private void addTask() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        tasks.add(new TaskBug(title, description));
        System.out.println("Added");
    }

    private void listTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + " -> " + tasks.get(i));
        }
    }

    private void completeTask() {
        System.out.print("Task number: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        tasks.get(index).markComplete();
        System.out.println("Completed");
    }

    private void deleteTask() {
        System.out.print("Task number: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        tasks.remove(index);
        System.out.println("Deleted");
    }
}

class TaskBug {
    private final String title;
    private final String description;
    private boolean completed;

    TaskBug(String title, String description) {
        this.title = title;
        this.description = description;
    }

    void markComplete() {
        completed = true;
    }

    @Override
    public String toString() {
        return (completed ? "[Done] " : "[Todo] ") + title + " - " + description;
    }
}

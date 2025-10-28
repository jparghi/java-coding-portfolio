package learning.phase1.week4.day16.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Menu-driven task tracker showcasing CRUD operations.
 */
public class MiniProjectApp {
    private final List<Task> tasks = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new MiniProjectApp().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> addTask();
                case "2" -> listTasks();
                case "3" -> updateStatus();
                case "4" -> deleteTask();
                case "5" -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Thanks for using the Task Tracker!");
    }

    private void printMenu() {
        System.out.println("\n==== Task Tracker ====");
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Update task status");
        System.out.println("4. Delete task");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private void addTask() {
        System.out.print("Task title: ");
        String title = scanner.nextLine();
        System.out.print("Task description: ");
        String description = scanner.nextLine();
        tasks.add(new Task(title, description));
        System.out.println("Task added!");
    }

    private void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one!");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private void updateStatus() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to update.");
            return;
        }
        listTasks();
        System.out.print("Select task number to mark complete: ");
        String input = scanner.nextLine();
        try {
            int index = Integer.parseInt(input) - 1;
            if (index < 0 || index >= tasks.size()) {
                System.out.println("Invalid index.");
                return;
            }
            tasks.get(index).markComplete();
            System.out.println("Task marked complete.");
        } catch (NumberFormatException ex) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to delete.");
            return;
        }
        listTasks();
        System.out.print("Select task number to delete: ");
        String input = scanner.nextLine();
        try {
            int index = Integer.parseInt(input) - 1;
            if (index < 0 || index >= tasks.size()) {
                System.out.println("Invalid index.");
                return;
            }
            tasks.remove(index);
            System.out.println("Task deleted.");
        } catch (NumberFormatException ex) {
            System.out.println("Please enter a valid number.");
        }
    }
}

class Task {
    private final String title;
    private final String description;
    private boolean completed;

    Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    void markComplete() {
        completed = true;
    }

    @Override
    public String toString() {
        return (completed ? "[Done] " : "[Todo] ") + title + " - " + description;
    }
}

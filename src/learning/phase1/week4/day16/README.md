# 🚀 Day 16 – Mini-Project (CLI Task Tracker)

Finale time! Combine loops, collections, methods, and error handling to build a mini CRUD-style console app.

---

## 🎯 Learning Goals

- ✅ Design a modular CLI using methods and loops
- ✅ Store data with collections and update it dynamically
- ✅ Validate input and handle exceptional scenarios
- ✅ Practice clean console UX and refactoring mindset

---

## 📘 Concept Review / Explanation

| Component | Implementation Idea | Pitfall |
| --------- | ------------------- | ------- |
| **Menu Loop** | `while` loop with switch on user choice | Forgetting to break or exit correctly |
| **Data Store** | `ArrayList` of custom objects | Modifying while iterating incorrectly |
| **Methods** | Separate actions: add, list, update, delete | Monolithic `main` becomes unreadable |
| **Validation** | Check indices and empty states | Crashing on invalid index |

🛠️ **Approach:** Sketch menu → model data → implement each action → test iteratively.

---

## 💻 Working Example Program

All working code in `src/` package `learning.phase1.week4.day16`.

### ✅ MiniProjectApp.java – Task Tracker CLI

```java
package learning.phase1.week4.day16.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MiniProjectApp {
    /**
     * Menu-driven task tracker demonstrating CRUD operations.
     */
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
```

---

## 🪲 Bug Fix Exercise

**MiniProjectAppBug.java** – Menu loop never updates the running flag when exiting and fails to validate indices before removing.

Hunt down the logic flows and ensure user input is checked thoroughly.

---

## 🧠 Practice Challenges

- 🗂️ Add persistence by saving tasks to a file on exit and reloading on start.
- ⏱️ Track due dates and list tasks sorted by deadline.
- ✅ Add filtering (show only completed / pending tasks).

---

## 🧘 Reflection Questions

- Which concepts from earlier days appeared naturally in this project?
- Where could you refactor further (e.g., service classes, enums)?
- How might you test this CLI automatically?

---

package com.astronaut.schedule;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final ScheduleManager manager;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(ScheduleManager manager) {
        this.manager = manager;
    }

    public void start() {
        while (true) {
            System.out.println("\nAstronaut Daily Schedule Organizer");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addTask();
                case 2 -> removeTask();
                case 3 -> viewTasks();
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addTask() {
        try {
            System.out.print("Enter description: ");
            String description = scanner.nextLine();
            System.out.print("Enter start time (HH:mm): ");
            String start = scanner.nextLine();
            System.out.print("Enter end time (HH:mm): ");
            String end = scanner.nextLine();
            System.out.print("Enter priority (High/Medium/Low): ");
            String priority = scanner.nextLine();

            Task task = TaskFactory.createTask(description, start, end, priority);
            manager.addTask(task);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeTask() {
        System.out.print("Enter task description to remove: ");
        String description = scanner.nextLine();
        if (manager.removeTask(description)) {
            System.out.println("Task removed successfully.");
        } else {
            System.out.println("Error: Task not found.");
        }
    }

    private void viewTasks() {
        List<Task> tasks = manager.viewTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
        } else {
            tasks.forEach(System.out::println);
        }
    }
}

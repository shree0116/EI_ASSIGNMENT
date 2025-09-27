package com.astronaut.schedule;

import java.util.*;

public class ScheduleManager {
    private static ScheduleManager instance;
    private final List<Task> tasks = new ArrayList<>();

    private ScheduleManager() {
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public boolean addTask(Task task) {
        for (Task t : tasks) {
            if (t.conflictsWith(task)) {
                System.out.println("Error: Task conflicts with existing task \"" + t.getDescription() + "\"");
                return false;
            }
        }
        tasks.add(task);
        tasks.sort(Comparator.comparing(Task::getStartTime));
        System.out.println("Task added successfully. No conflicts.");
        return true;
    }

    public boolean removeTask(String description) {
        return tasks.removeIf(t -> t.getDescription().equalsIgnoreCase(description));
    }

    public List<Task> viewTasks() {
        return new ArrayList<>(tasks);
    }
}

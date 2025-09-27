package com.astronaut.schedule;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Task {
    private final String description;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String priority;

    public Task(String description, String start, String end, String priority) {
        this.description = description;
        this.startTime = parseTime(start);
        this.endTime = parseTime(end);
        this.priority = priority;
    }

    private LocalTime parseTime(String time) {
        try {
            return LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Error: Invalid time format.");
        }
    }

    public boolean conflictsWith(Task other) {
        return !(endTime.isBefore(other.startTime) || startTime.isAfter(other.endTime));
    }

    public String getDescription() {
        return description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    @Override
    public String toString() {
        return startTime + " - " + endTime + ": " + description + " [" + priority + "]";
    }
}

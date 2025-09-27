package com.astronaut.schedule;

public class App {
    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        ConsoleUI ui = new ConsoleUI(manager);
        ui.start();
    }
}

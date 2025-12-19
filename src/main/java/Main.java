package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Task> tasks = List.of(
                new Task1Array(),
                new Task2Sort(),
                new Task3Stream(),
                new Task4HttpJson(),
                new Task5PortScanner()
        );

        int i = 1;
        for (Task task : tasks) {
            System.out.println("=== Задание " + i + " ===");
            task.start();
            i++;
        }
    }
}

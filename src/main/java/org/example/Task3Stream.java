package org.example;

import java.util.ArrayList;
import java.util.List;

public class Task3Stream implements Task {
    @Override
    public void start() {
        System.out.println("Задание 3. Stream API");

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Иванов Иван", 25, "IT", 80_000.0));
        employees.add(new Employee("Петров Петр", 35, "IT", 120_000.0));
        employees.add(new Employee("Сидорова Анна", 29, "HR", 70_000.0));
        employees.add(new Employee("Кузнецов Олег", 45, "Finance", 150_000.0));
        employees.add(new Employee("Смирнова Ольга", 31, "IT", 95_000.0));

        boolean exists = employees.stream()
                .anyMatch(e -> e.getSalary() > 100_000.0);

        System.out.println("Список сотрудников:");
        employees.forEach(System.out::println);
        System.out.println("Есть ли сотрудник с ЗП > 100000.00: " + exists);
    }

    @Override
    public void stop() {
        // ничего
    }
}

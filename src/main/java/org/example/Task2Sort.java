package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Task2Sort implements Task {
    @Override
    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Задание 2. Введите n: ");
        int n = scanner.nextInt();

        List<Double> list = new ArrayList<>(n);
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            list.add(random.nextDouble() * 100);
        }

        System.out.println("Исходный список:");
        System.out.println(list);

        insertionSort(list);

        System.out.println("Отсортированный список (вставками):");
        System.out.println(list);
    }

    private void insertionSort(List<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            double key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j) > key) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    @Override
    public void stop() {
        // ничего
    }
}

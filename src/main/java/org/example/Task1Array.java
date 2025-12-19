package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Task1Array implements Task {
    @Override
    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Задание 1. Введите n: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(101) - 50; // [-50;50]
        }

        int sumPositive = 0;
        for (int value : arr) {
            if (value > 0) {
                sumPositive += value;
            }
        }

        System.out.println("Массив: " + Arrays.toString(arr));
        System.out.println("Сумма положительных элементов: " + sumPositive);
    }

    @Override
    public void stop() {
        // ничего не делаем
    }
}

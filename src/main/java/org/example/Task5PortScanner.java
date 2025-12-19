package org.example;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Task5PortScanner implements Task {
    private volatile boolean running = false;
    private Thread worker;

    @Override
    public void start() {
        System.out.println("Задание 5. Сканирование портов");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите хост (например, localhost): ");
        String host = scanner.nextLine();
        System.out.print("Введите начальный порт: ");
        int fromPort = scanner.nextInt();
        System.out.print("Введите конечный порт: ");
        int toPort = scanner.nextInt();

        running = true;
        worker = new Thread(() -> scan(host, fromPort, toPort));
        worker.start();

        try {
            worker.join(); // в этой работе можно просто дождаться завершения
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void scan(String host, int fromPort, int toPort) {
        int timeoutMs = 200;
        for (int port = fromPort; port <= toPort && running; port++) {
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), timeoutMs);
                System.out.println("Открыт порт: " + port);
            } catch (IOException ignored) {
                // порт закрыт или недоступен
            }
        }
        System.out.println("Сканирование завершено");
    }

    @Override
    public void stop() {
        running = false;
        if (worker != null) {
            worker.interrupt();
        }
    }
}
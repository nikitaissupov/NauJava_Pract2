package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task4HttpJson implements Task {
    @Override
    public void start() {
        System.out.println("Задание 4. HTTP клиент и JSON (Host)");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/get"))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();
            System.out.println("Сырой ответ:");
            System.out.println(body);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(body);
            JsonNode headers = root.get("headers");
            String host = headers != null && headers.get("Host") != null
                    ? headers.get("Host").asText()
                    : "нет поля Host";

            System.out.println("Значение Host: " + host);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        // ничего
    }
}

package com.qa.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;

public class ApiUtils {

    private static final Logger log = LoggerFactory.getLogger(ApiUtils.class);
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    public static void createUser(
            String nome,
            String email,
            String password,
            boolean admin
    ) {

        String body = String.format(
                "{\"nome\":\"%s\",\"email\":\"%s\",\"password\":\"%s\",\"administrador\":\"%s\"}",
                nome, email, password, admin ? "true" : "false"
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ConfigReader.getApiBaseUrl() + "/usuarios"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        try {
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            log.debug("Usuário criado via API [{}] - status: {}", email, response.statusCode());
        } catch (Exception e) {
            throw new RuntimeException("Falha ao criar usuário via API: " + e.getMessage(), e);
        }
    }

    public static String generateUniqueEmail() {

        String id = UUID.randomUUID().toString().substring(0, 8);

        return "teste." + id + "@qa.com.br";
    }
}

package org.example;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PruebaHttpClient {

    public static void main(String[] args) {
        // URL de ejemplo: tasa entre USD y EUR
        String apiKey = "0eea835f050d1adff1042bc5";
        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/USD/EUR";

        try {
            // Crear cliente HTTP
            HttpClient client = HttpClient.newHttpClient();

            // Crear solicitud GET
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            // Enviar solicitud y recibir respuesta como String
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Mostrar el resultado
            System.out.println("Código de estado: " + response.statusCode());
            System.out.println("Cuerpo de la respuesta:\n" + response.body());

        } catch (IOException | InterruptedException e) {
            System.out.println("Error al hacer la solicitud HTTP: " + e.getMessage());
        }
    }
}

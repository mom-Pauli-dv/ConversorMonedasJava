package com.alurachallenge.conversormoneda;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaTasaDeCambio {

    private final String API_KEY = "64b830017e2a863f3f1f23d7";
    private final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public double obtenerTasa(String monedaBase, String monedaDestino) {
        String urlString = BASE_URL + API_KEY + "/latest/" + monedaBase;
        URI direccion = URI.create(urlString);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(response.body(), JsonObject.class);

            if (jsonObject.has("conversion_rates")) {
                JsonObject conversionRates = jsonObject.getAsJsonObject("conversion_rates");
                if (conversionRates.has(monedaDestino)) {
                    return conversionRates.get(monedaDestino).getAsDouble();
                } else {
                    System.err.println("La moneda de destino no se encontró en la respuesta de la API.");
                }
            } else {
                System.err.println("No se encontraron tasas de conversión en la respuesta de la API.");
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Error al obtener la tasa de cambio: " + e.getMessage());
        }
        return 0;
    }
}
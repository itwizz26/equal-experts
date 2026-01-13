package com.shopping;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class PriceClient {
    private static final String BASE_URL = "https://equalexperts.github.io/backend-take-home-test-data/";
    private final HttpClient httpClient;

    public PriceClient() {
        this.httpClient = HttpClient.newHttpClient();
    }

    public BigDecimal getPrice(String productName) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + productName.toLowerCase() + ".json"))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("Product not found: " + productName);
            }

            return new JSONObject(response.body()).getBigDecimal("price");
        } catch (Exception e) {
            throw new RuntimeException("Error connecting to Price API", e);
        }
    }
}
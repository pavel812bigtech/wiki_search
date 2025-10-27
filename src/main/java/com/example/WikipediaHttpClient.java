package com.example;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class WikipediaHttpClient {
    private final HttpClient client;

    public WikipediaHttpClient() {
        this.client = HttpClient.newHttpClient();
    }

    public String fetchData(String query) throws Exception {
        String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String urlString = "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=" + encodedQuery;
        System.out.println("Request URL: " + urlString); // Для дебаггинга
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .header("User-Agent", "WikiSearchBot/1.0 (pavel@example.com)")
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            System.err.println("Response body: " + response.body());
            throw new RuntimeException("HTTP error code: " + response.statusCode());
        }
        return response.body();
    }
}
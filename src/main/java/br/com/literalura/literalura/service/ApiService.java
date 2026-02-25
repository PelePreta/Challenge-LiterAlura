package br.com.literalura.literalura.service;

import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ApiService {
    private final HttpClient client = HttpClient.newHttpClient();

    public String buscarLivroPorTitulo(String titulo) throws Exception {
        String encodedTitulo = java.net.URLEncoder.encode(titulo, "UTF-8");
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("https://gutendex.com/books/?search=" + encodedTitulo))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
package service;

import com.google.gson.Gson;
import model.Moeda;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoeda {

    private static final String API_KEY = "SUA_CHAVE_AQUI";

    public Moeda conversao(String moedaBase, String moedaAlvo, double valor) {

        String endereco = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + moedaBase + "/" + moedaAlvo + "/" + valor;

        HttpRequest request;
        HttpClient client;
        client = HttpClient.newHttpClient();
        request = HttpRequest.newBuilder().uri(URI.create(endereco))
                .build();
        try {

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            return gson.fromJson(response.body(), Moeda.class);

        } catch (Exception e) {
            System.err.println("Não foi possível realizar a conversão: " + e.getMessage());
        }
        return null;
    }
}

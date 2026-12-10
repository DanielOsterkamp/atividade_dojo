package com.grupo6.api;

import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EnviarEquipe {

    private static final String ARENA = "https://qz489507-8080.brs.devtunnels.ms";

    public static void main(String[] args) throws Exception {
        String teamKey = System.getenv("TEAM_KEY");

        JsonMapper mapper = JsonMapper.builder().build();
        String equipeJson = mapper.writeValueAsString(equipe);

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(ARENA + "/api/equipes"))
                .header("Content-Type", "application/json")
                .header("X-Team-Key", equipe.getTeamKey())
                .header("X-Tunnel-Skip-AntiPhishing-Page", "true")
                .POST(HttpRequest.BodyPublishers.ofString(equipeJson))
                .build();

        HttpClient cliente = HttpClient.newHttpClient();
        HttpResponse<String> resposta = cliente.send(
                requisicao,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status HTTP: " + resposta.statusCode());
        System.out.println(resposta.body());
    }
}
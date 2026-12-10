package com.grupo6.api;

import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EnviarEquipe {

    private static final String ARENA =
            "https://qz489507-8080.brs.devtunnels.ms";

    public static void main(String[] args) throws Exception {
        String teamKey = System.getenv("TEAM_KEY");

        if (teamKey == null || !teamKey.matches("[a-zA-Z0-9_-]{4,40}")) {
            System.out.println(
                    "Configure TEAM_KEY com 4 a 40 letras, números, hífens ou sublinhados."
            );
            return;
        }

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
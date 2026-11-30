
package br.edu.poo.m0004.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class OpenDotaService {

    private static final String API_URL =
            "https://api.opendota.com/api/proMatches";

    private static final int LIMITE_PARTIDAS = 5;

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public OpenDotaService() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();

        objectMapper = new ObjectMapper();
    }

    public List<String> consultarPartidasRecentes()
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Erro na API. Código HTTP: " + response.statusCode()
            );
        }

        JsonNode partidas = objectMapper.readTree(response.body());

        List<String> resultados = new ArrayList<>();

        int limite = Math.min(partidas.size(), LIMITE_PARTIDAS);

        for (int i = 0; i < limite; i++) {

            JsonNode partida = partidas.get(i);

            long matchId = partida.path("match_id").asLong();

            String radiant = partida.path("radiant_name")
                    .asText("Radiant");

            String dire = partida.path("dire_name")
                    .asText("Dire");

            int radiantScore = partida.path("radiant_score").asInt();
            int direScore = partida.path("dire_score").asInt();

            boolean radiantWin = partida.path("radiant_win").asBoolean();

            String vencedor = radiantWin ? radiant : dire;

            long startTime = partida.path("start_time").asLong();

            String data = LocalDateTime.ofInstant(
                    Instant.ofEpochSecond(startTime),
                    ZoneId.systemDefault()
            ).format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
            );

            String informacao = """
                    Partida: %d
                    Radiant: %s (%d)
                    Dire: %s (%d)
                    Vencedor: %s
                    Data: %s
                    """.formatted(
                    matchId,
                    radiant,
                    radiantScore,
                    dire,
                    direScore,
                    vencedor,
                    data
            );

            resultados.add(informacao);
        }

        return resultados;
    }
}

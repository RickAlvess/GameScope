
package br.edu.poo.m0004.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GameMatch {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long id;
    private long playerId;
    private String result;
    private int kills;
    private int deaths;
    private int assists;
    private LocalDate matchDate;

    public GameMatch() {
    }

    public GameMatch(long playerId, String result, int kills,
                     int deaths, int assists, LocalDate matchDate) {
        this.playerId = playerId;
        this.result = result;
        this.kills = kills;
        this.deaths = deaths;
        this.assists = assists;
        this.matchDate = matchDate;
    }

    public GameMatch(long id, long playerId, String result, int kills,
                     int deaths, int assists, LocalDate matchDate) {
        this.id = id;
        this.playerId = playerId;
        this.result = result;
        this.kills = kills;
        this.deaths = deaths;
        this.assists = assists;
        this.matchDate = matchDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getDeaths() {
        return deaths;
    }

    public void setDeaths(int deaths) {
        this.deaths = deaths;
    }

    public int getAssists() {
        return assists;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Jogador: " + playerId +
                " | Resultado: " + result +
                " | Kills: " + kills +
                " | Deaths: " + deaths +
                " | Assists: " + assists +
                " | Data: " + (matchDate != null
                ? matchDate.format(DATE_FORMATTER)
                : "Não informada");
    }
}

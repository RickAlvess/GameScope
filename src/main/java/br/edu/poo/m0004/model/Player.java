
package br.edu.poo.m0004.model;

public class Player {

    private long id;
    private String nickname;
    private String game;
    private String platform;

    public Player() {
    }

    public Player(String nickname, String game, String platform) {
        this.nickname = nickname;
        this.game = game;
        this.platform = platform;
    }

    public Player(long id, String nickname, String game, String platform) {
        this.id = id;
        this.nickname = nickname;
        this.game = game;
        this.platform = platform;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nickname: " + nickname +
                " | Jogo: " + game +
                " | Plataforma: " + platform;
    }
}

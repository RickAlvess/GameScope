
package br.edu.poo.m0004.dao;

import br.edu.poo.m0004.database.DatabaseConnection;
import br.edu.poo.m0004.model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {

    // Cadastrar jogador
    public void create(Player player) throws SQLException {
        String sql = "INSERT INTO players (nickname, game, platform) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getNickname());
            stmt.setString(2, player.getGame());
            stmt.setString(3, player.getPlatform());

            stmt.executeUpdate();
        }
    }

    // Listar todos os jogadores
    public List<Player> findAll() throws SQLException {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Player player = new Player(
                        rs.getLong("id"),
                        rs.getString("nickname"),
                        rs.getString("game"),
                        rs.getString("platform")
                );

                players.add(player);
            }
        }

        return players;
    }

    // Buscar jogador por ID
    public Player findById(long id) throws SQLException {
        String sql = "SELECT * FROM players WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Player(
                            rs.getLong("id"),
                            rs.getString("nickname"),
                            rs.getString("game"),
                            rs.getString("platform")
                    );
                }
            }
        }

        return null;
    }

    // Atualizar jogador
    public boolean update(Player player) throws SQLException {
        String sql = "UPDATE players SET nickname = ?, game = ?, platform = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getNickname());
            stmt.setString(2, player.getGame());
            stmt.setString(3, player.getPlatform());
            stmt.setLong(4, player.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Excluir jogador
    public boolean delete(long id) throws SQLException {
        String sql = "DELETE FROM players WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            return stmt.executeUpdate() > 0;
        }
    }
}

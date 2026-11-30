
package br.edu.poo.m0004.dao;

import br.edu.poo.m0004.database.DatabaseConnection;
import br.edu.poo.m0004.model.GameMatch;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameMatchDAO {

    // Cadastrar partida
    public void create(GameMatch match) throws SQLException {
        String sql = "INSERT INTO game_matches " +
                "(player_id, result, kills, deaths, assists, match_date) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, match.getPlayerId());
            stmt.setString(2, match.getResult());
            stmt.setInt(3, match.getKills());
            stmt.setInt(4, match.getDeaths());
            stmt.setInt(5, match.getAssists());
            stmt.setDate(6, Date.valueOf(match.getMatchDate()));

            stmt.executeUpdate();
        }
    }

    // Listar todas as partidas
    public List<GameMatch> findAll() throws SQLException {
        List<GameMatch> matches = new ArrayList<>();
        String sql = "SELECT * FROM game_matches ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                matches.add(mapResultSet(rs));
            }
        }

        return matches;
    }

    // Buscar partida por ID
    public GameMatch findById(long id) throws SQLException {
        String sql = "SELECT * FROM game_matches WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }
        }

        return null;
    }

    // Listar partidas de um jogador
    public List<GameMatch> findByPlayerId(long playerId) throws SQLException {
        List<GameMatch> matches = new ArrayList<>();
        String sql = "SELECT * FROM game_matches WHERE player_id = ? ORDER BY match_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, playerId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    matches.add(mapResultSet(rs));
                }
            }
        }

        return matches;
    }

    // Atualizar partida
    public boolean update(GameMatch match) throws SQLException {
        String sql = "UPDATE game_matches SET player_id = ?, result = ?, " +
                "kills = ?, deaths = ?, assists = ?, match_date = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, match.getPlayerId());
            stmt.setString(2, match.getResult());
            stmt.setInt(3, match.getKills());
            stmt.setInt(4, match.getDeaths());
            stmt.setInt(5, match.getAssists());
            stmt.setDate(6, Date.valueOf(match.getMatchDate()));
            stmt.setLong(7, match.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Excluir partida
    public boolean delete(long id) throws SQLException {
        String sql = "DELETE FROM game_matches WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            return stmt.executeUpdate() > 0;
        }
    }

    // Converter resultado do banco em objeto
    private GameMatch mapResultSet(ResultSet rs) throws SQLException {
        return new GameMatch(
                rs.getLong("id"),
                rs.getLong("player_id"),
                rs.getString("result"),
                rs.getInt("kills"),
                rs.getInt("deaths"),
                rs.getInt("assists"),
                rs.getDate("match_date").toLocalDate()
        );
    }
}

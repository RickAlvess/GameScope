
package br.edu.poo.m0004.service;

import br.edu.poo.m0004.dao.GameMatchDAO;
import br.edu.poo.m0004.dao.PlayerDAO;
import br.edu.poo.m0004.model.GameMatch;
import br.edu.poo.m0004.model.Player;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class GameMatchService {

    private final GameMatchDAO matchDAO = new GameMatchDAO();
    private final PlayerDAO playerDAO = new PlayerDAO();

    // Cadastrar partida
    public void create(GameMatch match) throws SQLException {
        validateMatch(match);
        matchDAO.create(match);
    }

    // Listar todas as partidas
    public List<GameMatch> findAll() throws SQLException {
        return matchDAO.findAll();
    }

    // Buscar partida por ID
    public GameMatch findById(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return matchDAO.findById(id);
    }

    // Listar partidas de um jogador
    public List<GameMatch> findByPlayerId(long playerId) throws SQLException {
        if (playerId <= 0) {
            throw new IllegalArgumentException("ID do jogador inválido.");
        }

        return matchDAO.findByPlayerId(playerId);
    }

    // Atualizar partida
    public boolean update(GameMatch match) throws SQLException {
        if (match == null || match.getId() <= 0) {
            throw new IllegalArgumentException("Partida ou ID inválido.");
        }

        validateMatch(match);
        return matchDAO.update(match);
    }

    // Excluir partida
    public boolean delete(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return matchDAO.delete(id);
    }

    // Validar dados da partida
    private void validateMatch(GameMatch match) throws SQLException {
        if (match == null) {
            throw new IllegalArgumentException("Partida não informada.");
        }

        if (match.getPlayerId() <= 0) {
            throw new IllegalArgumentException("ID do jogador inválido.");
        }

        Player player = playerDAO.findById(match.getPlayerId());

        if (player == null) {
            throw new IllegalArgumentException("Jogador não encontrado.");
        }

        if (!"VITORIA".equals(match.getResult())
                && !"DERROTA".equals(match.getResult())) {
            throw new IllegalArgumentException("Resultado deve ser VITORIA ou DERROTA.");
        }

        if (match.getKills() < 0 || match.getDeaths() < 0 || match.getAssists() < 0) {
            throw new IllegalArgumentException("Kills, deaths e assists não podem ser negativos.");
        }

        if (match.getMatchDate() == null) {
            throw new IllegalArgumentException("A data da partida é obrigatória.");
        }

        if (match.getMatchDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data da partida não pode ser futura.");
        }
    }
}

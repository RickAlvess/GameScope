
package br.edu.poo.m0004.service;

import br.edu.poo.m0004.dao.PlayerDAO;
import br.edu.poo.m0004.model.Player;

import java.sql.SQLException;
import java.util.List;

public class PlayerService {

    private final PlayerDAO playerDAO = new PlayerDAO();

    // Cadastrar jogador
    public void create(Player player) throws SQLException {
        validatePlayer(player);
        player.setNickname(player.getNickname().trim());
        player.setGame(player.getGame().trim());
        player.setPlatform(player.getPlatform().trim());

        playerDAO.create(player);
    }

    // Listar jogadores
    public List<Player> findAll() throws SQLException {
        return playerDAO.findAll();
    }

    // Buscar jogador por ID
    public Player findById(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return playerDAO.findById(id);
    }

    // Atualizar jogador
    public boolean update(Player player) throws SQLException {
        if (player == null || player.getId() <= 0) {
            throw new IllegalArgumentException("Jogador ou ID inválido.");
        }

        validatePlayer(player);

        player.setNickname(player.getNickname().trim());
        player.setGame(player.getGame().trim());
        player.setPlatform(player.getPlatform().trim());

        return playerDAO.update(player);
    }

    // Excluir jogador
    public boolean delete(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return playerDAO.delete(id);
    }

    // Validar dados do jogador
    private void validatePlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Jogador não informado.");
        }

        if (player.getNickname() == null || player.getNickname().isBlank()) {
            throw new IllegalArgumentException("O nickname é obrigatório.");
        }

        if (player.getNickname().trim().length() > 40) {
            throw new IllegalArgumentException("O nickname deve ter até 40 caracteres.");
        }

        if (player.getGame() == null || player.getGame().isBlank()) {
            throw new IllegalArgumentException("O jogo é obrigatório.");
        }

        if (player.getGame().trim().length() > 50) {
            throw new IllegalArgumentException("O nome do jogo deve ter até 50 caracteres.");
        }

        if (player.getPlatform() == null || player.getPlatform().isBlank()) {
            throw new IllegalArgumentException("A plataforma é obrigatória.");
        }

        if (player.getPlatform().trim().length() > 30) {
            throw new IllegalArgumentException("A plataforma deve ter até 30 caracteres.");
        }
    }
}

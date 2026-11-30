
package br.edu.poo.m0004.service;

import br.edu.poo.m0004.model.GameMatch;
import br.edu.poo.m0004.model.Player;

import java.sql.SQLException;
import java.util.List;

public class PlayerStatisticsService {

    private final PlayerService playerService = new PlayerService();
    private final GameMatchService gameMatchService = new GameMatchService();

    public String gerarRelatorio(long playerId) throws SQLException {

        Player player = playerService.findById(playerId);

        if (player == null) {
            throw new IllegalArgumentException("Jogador não encontrado.");
        }

        List<GameMatch> partidas =
                gameMatchService.findByPlayerId(playerId);

        int vitorias = 0;
        int derrotas = 0;

        for (GameMatch partida : partidas) {
            if (partida.getResult().equals("VITORIA")) {
                vitorias++;
            } else if (partida.getResult().equals("DERROTA")) {
                derrotas++;
            }
        }

        int total = partidas.size();

        double taxaVitoria = total == 0
                ? 0
                : (vitorias * 100.0) / total;

        return String.format("""
                ===== ESTATISTICAS DO JOGADOR =====
                Nickname: %s
                Jogo: %s
                Total de partidas: %d
                Vitórias: %d
                Derrotas: %d
                Taxa de vitória: %.2f%%
                """,
                player.getNickname(),
                player.getGame(),
                total,
                vitorias,
                derrotas,
                taxaVitoria
        );
    }
}

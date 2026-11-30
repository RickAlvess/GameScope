
package br.edu.poo.m0004.menu;

import br.edu.poo.m0004.service.PlayerStatisticsService;

import java.sql.SQLException;
import java.util.Scanner;

public class StatisticsMenu {

    private final Scanner scanner;
    private final PlayerStatisticsService statisticsService =
            new PlayerStatisticsService();

    public StatisticsMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showMenu() {

        System.out.println("\n===== ESTATISTICAS =====");
        System.out.print("Digite o ID do jogador: ");

        try {
            long playerId = Long.parseLong(scanner.nextLine().trim());

            String relatorio = statisticsService.gerarRelatorio(playerId);

            System.out.println(relatorio);

        } catch (NumberFormatException e) {
            System.out.println("Digite um ID válido.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao consultar estatísticas: " + e.getMessage());
        }
    }
}

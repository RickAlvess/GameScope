
package br.edu.poo.m0004;

import br.edu.poo.m0004.api.OpenDotaService;
import br.edu.poo.m0004.menu.GameMatchMenu;
import br.edu.poo.m0004.menu.PlayerMenu;
import br.edu.poo.m0004.menu.StatisticsMenu;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PlayerMenu playerMenu = new PlayerMenu(scanner);
        GameMatchMenu gameMatchMenu = new GameMatchMenu(scanner);
        StatisticsMenu statisticsMenu = new StatisticsMenu(scanner);

        int option;

        do {
            System.out.println("\n========== GAMESCOPE ==========");
            System.out.println("1 - Gerenciar jogadores");
            System.out.println("2 - Gerenciar partidas");
            System.out.println("3 - Consultar partidas profissionais (OpenDota)");
            System.out.println("4 - Consultar estatísticas de jogador");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite uma opção válida.");
                option = -1;
                continue;
            }

            switch (option) {
                case 1 -> playerMenu.showMenu();

                case 2 -> gameMatchMenu.showMenu();

                case 3 -> consultarOpenDota();

                case 4 -> statisticsMenu.showMenu();

                case 0 -> System.out.println("Encerrando o GameScope...");

                default -> System.out.println("Opção inválida.");
            }

        } while (option != 0);

        scanner.close();
    }

    private static void consultarOpenDota() {

        System.out.println("\n===== PARTIDAS PROFISSIONAIS DE DOTA 2 =====");
        System.out.println("Consultando partidas recentes...");

        OpenDotaService service = new OpenDotaService();

        try {
            List<String> partidas = service.consultarPartidasRecentes();

            if (partidas.isEmpty()) {
                System.out.println("Nenhuma partida encontrada.");
                return;
            }

            System.out.println("\n--- PARTIDAS ENCONTRADAS ---");

            for (String partida : partidas) {
                System.out.println(partida);
                System.out.println("----------------------------");
            }

        } catch (IOException e) {
            System.out.println("Erro ao consultar a OpenDota: " + e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consulta interrompida.");
        }
    }
}

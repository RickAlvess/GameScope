
package br.edu.poo.m0004.menu;

import br.edu.poo.m0004.model.Player;
import br.edu.poo.m0004.service.PlayerService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class PlayerMenu {

    private final Scanner scanner;
    private final PlayerService playerService = new PlayerService();

    public PlayerMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showMenu() {
        int option;

        do {
            System.out.println("\n===== GERENCIAR JOGADORES =====");
            System.out.println("1 - Cadastrar jogador");
            System.out.println("2 - Listar jogadores");
            System.out.println("3 - Atualizar jogador");
            System.out.println("4 - Excluir jogador");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            option = readInt();

            try {
                switch (option) {
                    case 1 -> createPlayer();
                    case 2 -> listPlayers();
                    case 3 -> updatePlayer();
                    case 4 -> deletePlayer();
                    case 0 -> System.out.println("Voltando ao menu principal...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro ao acessar o banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (option != 0);
    }

    private void createPlayer() throws SQLException {
        System.out.println("\n--- CADASTRAR JOGADOR ---");

        String nickname = readText("Nickname: ");
        String game = readText("Jogo: ");
        String platform = readText("Plataforma: ");

        Player player = new Player(nickname, game, platform);
        playerService.create(player);

        System.out.println("Jogador cadastrado com sucesso!");
    }

    private void listPlayers() throws SQLException {
        System.out.println("\n--- JOGADORES CADASTRADOS ---");

        List<Player> players = playerService.findAll();

        if (players.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (Player player : players) {
            System.out.println(player);
        }
    }

    private void updatePlayer() throws SQLException {
        System.out.println("\n--- ATUALIZAR JOGADOR ---");

        long id = readLong("ID do jogador: ");
        Player player = playerService.findById(id);

        if (player == null) {
            System.out.println("Jogador não encontrado.");
            return;
        }

        System.out.println("Dados atuais: " + player);

        String nickname = readText("Novo nickname: ");
        String game = readText("Novo jogo: ");
        String platform = readText("Nova plataforma: ");

        player.setNickname(nickname);
        player.setGame(game);
        player.setPlatform(platform);

        if (playerService.update(player)) {
            System.out.println("Jogador atualizado com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar o jogador.");
        }
    }

    private void deletePlayer() throws SQLException {
        System.out.println("\n--- EXCLUIR JOGADOR ---");

        long id = readLong("ID do jogador: ");
        Player player = playerService.findById(id);

        if (player == null) {
            System.out.println("Jogador não encontrado.");
            return;
        }

        System.out.println("Jogador: " + player);
        System.out.print("Confirma a exclusão? (S/N): ");

        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("S")) {
            if (playerService.delete(id)) {
                System.out.println("Jogador excluído com sucesso!");
            }
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

    private String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("O campo não pode ficar vazio.");
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }

    private long readLong(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um ID válido.");
            }
        }
    }
}

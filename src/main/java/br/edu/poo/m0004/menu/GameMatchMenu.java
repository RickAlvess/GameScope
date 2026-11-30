
package br.edu.poo.m0004.menu;

import br.edu.poo.m0004.model.GameMatch;
import br.edu.poo.m0004.service.GameMatchService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class GameMatchMenu {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Scanner scanner;
    private final GameMatchService gameMatchService = new GameMatchService();

    public GameMatchMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showMenu() {
        int option;

        do {
            System.out.println("\n===== GERENCIAR PARTIDAS =====");
            System.out.println("1 - Cadastrar partida");
            System.out.println("2 - Listar todas as partidas");
            System.out.println("3 - Listar partidas por jogador");
            System.out.println("4 - Atualizar partida");
            System.out.println("5 - Excluir partida");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            option = readInt();

            try {
                switch (option) {
                    case 1 -> createMatch();
                    case 2 -> listMatches();
                    case 3 -> listMatchesByPlayer();
                    case 4 -> updateMatch();
                    case 5 -> deleteMatch();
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

    private void createMatch() throws SQLException {
        System.out.println("\n--- CADASTRAR PARTIDA ---");

        long playerId = readLong("ID do jogador: ");
        String result = readResult();
        int kills = readNonNegativeInt("Kills: ");
        int deaths = readNonNegativeInt("Deaths: ");
        int assists = readNonNegativeInt("Assists: ");
        LocalDate matchDate = readDate("Data da partida (DD/MM/AAAA): ");

        GameMatch match = new GameMatch(
                playerId, result, kills, deaths, assists, matchDate
        );

        gameMatchService.create(match);

        System.out.println("Partida cadastrada com sucesso!");
    }

    private void listMatches() throws SQLException {
        System.out.println("\n--- TODAS AS PARTIDAS ---");

        List<GameMatch> matches = gameMatchService.findAll();

        if (matches.isEmpty()) {
            System.out.println("Nenhuma partida cadastrada.");
            return;
        }

        for (GameMatch match : matches) {
            System.out.println(match);
        }
    }

    private void listMatchesByPlayer() throws SQLException {
        System.out.println("\n--- PARTIDAS POR JOGADOR ---");

        long playerId = readLong("ID do jogador: ");
        List<GameMatch> matches = gameMatchService.findByPlayerId(playerId);

        if (matches.isEmpty()) {
            System.out.println("Nenhuma partida encontrada para esse jogador.");
            return;
        }

        for (GameMatch match : matches) {
            System.out.println(match);
        }
    }

    private void updateMatch() throws SQLException {
        System.out.println("\n--- ATUALIZAR PARTIDA ---");

        long id = readLong("ID da partida: ");
        GameMatch match = gameMatchService.findById(id);

        if (match == null) {
            System.out.println("Partida não encontrada.");
            return;
        }

        System.out.println("Dados atuais: " + match);

        long playerId = readLong("Novo ID do jogador: ");
        String result = readResult();
        int kills = readNonNegativeInt("Novas kills: ");
        int deaths = readNonNegativeInt("Novas deaths: ");
        int assists = readNonNegativeInt("Novas assists: ");
        LocalDate matchDate = readDate("Nova data (DD/MM/AAAA): ");

        match.setPlayerId(playerId);
        match.setResult(result);
        match.setKills(kills);
        match.setDeaths(deaths);
        match.setAssists(assists);
        match.setMatchDate(matchDate);

        if (gameMatchService.update(match)) {
            System.out.println("Partida atualizada com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar a partida.");
        }
    }

    private void deleteMatch() throws SQLException {
        System.out.println("\n--- EXCLUIR PARTIDA ---");

        long id = readLong("ID da partida: ");
        GameMatch match = gameMatchService.findById(id);

        if (match == null) {
            System.out.println("Partida não encontrada.");
            return;
        }

        System.out.println("Partida: " + match);
        System.out.print("Confirma a exclusão? (S/N): ");

        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("S")) {
            if (gameMatchService.delete(id)) {
                System.out.println("Partida excluída com sucesso!");
            }
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

    private String readResult() {
        while (true) {
            System.out.println("Resultado:");
            System.out.println("1 - Vitória");
            System.out.println("2 - Derrota");
            System.out.print("Escolha: ");

            int option = readInt();

            if (option == 1) {
                return "VITORIA";
            }

            if (option == 2) {
                return "DERROTA";
            }

            System.out.println("Escolha inválida.");
        }
    }

    private LocalDate readDate(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            try {
                LocalDate date = LocalDate.parse(value, DATE_FORMATTER);

                if (date.isAfter(LocalDate.now())) {
                    System.out.println("A data não pode ser futura.");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato DD/MM/AAAA.");
            }
        }
    }

    private int readNonNegativeInt(String message) {
        while (true) {
            int value = readInt(message);

            if (value >= 0) {
                return value;
            }

            System.out.println("O valor não pode ser negativo.");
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
        return readInt("Digite um número válido: ", false);
    }

    private int readInt(String message) {
        return readInt(message, true);
    }

    private int readInt(String message, boolean showMessage) {
        while (true) {
            if (showMessage) {
                System.out.print(message);
            }

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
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

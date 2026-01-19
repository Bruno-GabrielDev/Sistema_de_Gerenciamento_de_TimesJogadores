package view;

import model.Player;
import model.Team;
import controller.TeamController;

import java.util.List;
import java.util.Scanner;

public class TeamView {
    private TeamController controller;
    private Scanner scanner;

    public TeamView() {
        this.controller = new TeamController();
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        int option;
        do {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE TIMES =====");
            System.out.println("1. Criar Time");
            System.out.println("2. Listar Times");
            System.out.println("3. Atualizar Time");
            System.out.println("4. Deletar Time");
            System.out.println("5. Adicionar Jogador");
            System.out.println("6. Remover Jogador");
            System.out.println("7. Substituir Jogador");
            System.out.println("8. Definir Capitão");
            System.out.println("9. Ver Jogadores em Campo");
            System.out.println("10. Ver Jogadores no Banco");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();
            scanner.nextLine(); // Consumir quebra de linha

            switch (option) {
                case 1 -> createTeam();
                case 2 -> listTeams();
                case 3 -> updateTeam();
                case 4 -> deleteTeam();
                case 5 -> addPlayer();
                case 6 -> removePlayer();
                case 7 -> substitutePlayer();
                case 8 -> setCaptain();
                case 9 -> showFieldedPlayers();
                case 10 -> showOutfieldedPlayers();
                case 0 -> System.out.println("Sistema encerrado!");
                default -> System.out.println("Opção inválida!");
            }
        } while (option != 0);
    }

    private void createTeam() {
        System.out.print("Nome do time: ");
        String name = scanner.nextLine();
        System.out.print("Localização base: ");
        String location = scanner.nextLine();
        System.out.print("Nome do técnico: ");
        String coach = scanner.nextLine();

        controller.createTeam(name, location, coach);
    }

    private void listTeams() {
        List<Team> teams = controller.getAllTeams();
        System.out.println("\n===== TIMES CADASTRADOS =====");
        for (Team team : teams) {
            System.out.println(team);
            System.out.println("  Jogadores: " + team.getPlayers().size());
        }
    }

    private void updateTeam() {
        System.out.print("ID do time: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Novo nome: ");
        String name = scanner.nextLine();
        System.out.print("Nova localização: ");
        String location = scanner.nextLine();
        System.out.print("Novo técnico: ");
        String coach = scanner.nextLine();

        controller.updateTeam(id, name, location, coach);
    }

    private void deleteTeam() {
        System.out.print("ID do time: ");
        int id = scanner.nextInt();
        controller.deleteTeam(id);
    }

    private void addPlayer() {
        System.out.print("ID do time: ");
        int teamId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome do jogador: ");
        String name = scanner.nextLine();
        System.out.print("Número da camisa: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Posição: ");
        String position = scanner.nextLine();
        System.out.print("Está em campo? (true/false): ");
        boolean isFielded = scanner.nextBoolean();

        controller.addPlayerToTeam(teamId, name, number, position, isFielded);
    }

    private void removePlayer() {
        System.out.print("ID do jogador: ");
        int playerId = scanner.nextInt();
        controller.removePlayerFromTeam(playerId);
    }

    private void substitutePlayer() {
        System.out.print("ID do time: ");
        int teamId = scanner.nextInt();
        System.out.print("ID do jogador que entra: ");
        int substituteId = scanner.nextInt();
        System.out.print("ID do jogador que sai: ");
        int starterId = scanner.nextInt();

        controller.substitutePlayer(teamId, substituteId, starterId);
    }

    private void setCaptain() {
        System.out.print("ID do time: ");
        int teamId = scanner.nextInt();
        System.out.print("ID do jogador capitão: ");
        int playerId = scanner.nextInt();

        controller.setCaptain(teamId, playerId);
    }

    private void showFieldedPlayers() {
        System.out.print("ID do time: ");
        int teamId = scanner.nextInt();

        List<Player> players = controller.getFieldedPlayers(teamId);
        System.out.println("\n===== JOGADORES EM CAMPO =====");
        for (Player player : players) {
            System.out.println(player);
        }
    }

    private void showOutfieldedPlayers() {
        System.out.print("ID do time: ");
        int teamId = scanner.nextInt();

        List<Player> players = controller.getOutfieldedPlayers(teamId);
        System.out.println("\n===== JOGADORES NO BANCO =====");
        for (Player player : players) {
            System.out.println(player);
        }
    }
}
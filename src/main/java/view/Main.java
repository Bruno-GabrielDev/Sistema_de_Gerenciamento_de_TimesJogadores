package view;

import persistence.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        // Inicializar banco de dados
        DatabaseConnection.initDatabase();

        // Iniciar aplicação
        TeamView view = new TeamView();
        view.showMenu();
    }
}
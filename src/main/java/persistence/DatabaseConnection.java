package persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:team_management.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Criar tabela teams
            String createTeamsTable = """
                CREATE TABLE IF NOT EXISTS teams (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL UNIQUE,
                    base_location TEXT NOT NULL,
                    coach_name TEXT NOT NULL
                )
                """;

            // Criar tabela players
            String createPlayersTable = """
                CREATE TABLE IF NOT EXISTS players (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    number INTEGER NOT NULL,
                    position TEXT NOT NULL,
                    is_fielded BOOLEAN NOT NULL DEFAULT 0,
                    team_id INTEGER,
                    FOREIGN KEY (team_id) REFERENCES teams (id) ON DELETE CASCADE,
                    UNIQUE(number, team_id)
                )
                """;

            stmt.execute(createTeamsTable);
            stmt.execute(createPlayersTable);

        } catch (SQLException e) {
            System.err.println("Erro ao inicializar banco: " + e.getMessage());
        }
    }
}
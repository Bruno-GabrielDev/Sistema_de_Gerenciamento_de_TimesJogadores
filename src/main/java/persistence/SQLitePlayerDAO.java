package persistence;

import model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLitePlayerDAO implements PlayerDAO {

    @Override
    public void insert(Player player) {
        String sql = "INSERT INTO players (name, number, position, is_fielded, team_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, player.getName());
            pstmt.setInt(2, player.getNumber());
            pstmt.setString(3, player.getPosition());
            pstmt.setBoolean(4, player.isFielded());
            pstmt.setInt(5, player.getTeamId());

            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    player.setId(keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir jogador: " + e.getMessage());
        }
    }

    @Override
    public void update(Player player) {
        String sql = "UPDATE players SET name = ?, number = ?, position = ?, is_fielded = ?, team_id = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, player.getName());
            pstmt.setInt(2, player.getNumber());
            pstmt.setString(3, player.getPosition());
            pstmt.setBoolean(4, player.isFielded());
            pstmt.setInt(5, player.getTeamId());
            pstmt.setInt(6, player.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar jogador: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM players WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar jogador: " + e.getMessage());
        }
    }

    @Override
    public Player findById(int id) {
        String sql = "SELECT * FROM players WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPlayer(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar jogador: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Player> findAll() {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                players.add(mapResultSetToPlayer(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar jogadores: " + e.getMessage());
        }

        return players;
    }

    @Override
    public List<Player> findByTeamId(int teamId) {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players WHERE team_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teamId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    players.add(mapResultSetToPlayer(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar jogadores por time: " + e.getMessage());
        }

        return players;
    }

    @Override
    public List<Player> findFieldedPlayersByTeamId(int teamId) {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players WHERE team_id = ? AND is_fielded = 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teamId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    players.add(mapResultSetToPlayer(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar jogadores em campo: " + e.getMessage());
        }

        return players;
    }

    private Player mapResultSetToPlayer(ResultSet rs) throws SQLException {
        return new Player(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("number"),
                rs.getString("position"),
                rs.getBoolean("is_fielded"),
                rs.getInt("team_id")
        );
    }
}
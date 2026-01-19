package persistence;

import model.Player;
import model.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLiteTeamDAO implements TeamDAO {

    @Override
    public void insert(Team team) {
        String sql = "INSERT INTO teams (name, base_location, coach_name) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, team.getName());
            pstmt.setString(2, team.getBaseLocation());
            pstmt.setString(3, team.getCoachName());

            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    team.setId(keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir time: " + e.getMessage());
        }
    }

    @Override
    public void update(Team team) {
        String sql = "UPDATE teams SET name = ?, base_location = ?, coach_name = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, team.getName());
            pstmt.setString(2, team.getBaseLocation());
            pstmt.setString(3, team.getCoachName());
            pstmt.setInt(4, team.getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar time: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM teams WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar time: " + e.getMessage());
        }
    }

    @Override
    public Team findById(int id) {
        String sql = "SELECT * FROM teams WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Team team = mapResultSetToTeam(rs);
                    loadPlayersForTeam(team);
                    return team;
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar time: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Team> findAll() {
        List<Team> teams = new ArrayList<>();
        String sql = "SELECT * FROM teams";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Team team = mapResultSetToTeam(rs);
                loadPlayersForTeam(team);
                teams.add(team);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar times: " + e.getMessage());
        }

        return teams;
    }

    @Override
    public Team findByName(String name) {
        String sql = "SELECT * FROM teams WHERE name = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Team team = mapResultSetToTeam(rs);
                    loadPlayersForTeam(team);
                    return team;
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar time por nome: " + e.getMessage());
        }

        return null;
    }

    private Team mapResultSetToTeam(ResultSet rs) throws SQLException {
        return new Team(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("base_location"),
                rs.getString("coach_name")
        );
    }

    private void loadPlayersForTeam(Team team) {
        DAOFactory factory = DAOFactory.getDAOFactory(1);
        PlayerDAO playerDAO = factory.createPlayerDAO();
        List<Player> players = playerDAO.findByTeamId(team.getId());
        team.setPlayers(players);
    }
}
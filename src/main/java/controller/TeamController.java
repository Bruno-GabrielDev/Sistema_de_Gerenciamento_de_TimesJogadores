package controller;

import model.Player;
import model.Team;
import persistence.*;

import java.util.List;

public class TeamController {
    private TeamDAO teamDAO;
    private PlayerDAO playerDAO;

    public TeamController() {
        DAOFactory factory = DAOFactory.getDAOFactory(1);
        this.teamDAO = factory.createTeamDAO();
        this.playerDAO = factory.createPlayerDAO();
    }

    public void createTeam(String name, String baseLocation, String coachName) {
        Team team = new Team(name, baseLocation, coachName);
        teamDAO.insert(team);
        System.out.println("Time criado com sucesso: " + team);
    }

    public void updateTeam(int id, String name, String baseLocation, String coachName) {
        Team team = teamDAO.findById(id);
        if (team != null) {
            team.setName(name);
            team.setBaseLocation(baseLocation);
            team.setCoachName(coachName);
            teamDAO.update(team);
            System.out.println("Time atualizado com sucesso: " + team);
        }
    }

    public void deleteTeam(int id) {
        teamDAO.delete(id);
        System.out.println("Time deletado com sucesso.");
    }

    public Team getTeamById(int id) {
        return teamDAO.findById(id);
    }

    public List<Team> getAllTeams() {
        return teamDAO.findAll();
    }

    public void addPlayerToTeam(int teamId, String playerName, int number, String position, boolean isFielded) {
        Team team = teamDAO.findById(teamId);
        if (team != null) {
            Player player = new Player(playerName, number, position, isFielded);
            player.setTeamId(teamId);
            playerDAO.insert(player);
            team.addPlayer(player);
            System.out.println("Jogador adicionado ao time: " + player);
        }
    }

    public void removePlayerFromTeam(int playerId) {
        Player player = playerDAO.findById(playerId);
        if (player != null) {
            Team team = teamDAO.findById(player.getTeamId());
            if (team != null) {
                team.removePlayer(player);
                playerDAO.delete(playerId);
                System.out.println("Jogador removido do time: " + player);
            }
        }
    }

    public void substitutePlayer(int teamId, int substituteId, int starterId) {
        Team team = teamDAO.findById(teamId);
        Player substitute = playerDAO.findById(substituteId);
        Player starter = playerDAO.findById(starterId);

        if (team != null && substitute != null && starter != null) {
            team.substitute(substitute, starter);
            playerDAO.update(substitute);
            playerDAO.update(starter);
            System.out.println("Substituição realizada: " + substitute.getName() + " entrou, " + starter.getName() + " saiu");
        }
    }

    public void setCaptain(int teamId, int playerId) {
        Team team = teamDAO.findById(teamId);
        Player player = playerDAO.findById(playerId);

        if (team != null && player != null) {
            team.setCaptain(player);
        }
    }

    public List<Player> getFieldedPlayers(int teamId) {
        return playerDAO.findFieldedPlayersByTeamId(teamId);
    }

    public List<Player> getOutfieldedPlayers(int teamId) {
        Team team = teamDAO.findById(teamId);
        return team != null ? team.getOutfieldedPlayers() : List.of();
    }
}
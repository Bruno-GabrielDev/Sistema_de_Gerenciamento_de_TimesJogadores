package persistence;

import model.Player;

import java.util.List;

public interface PlayerDAO {
    void insert(Player player);
    void update(Player player);
    void delete(int id);
    Player findById(int id);
    List<Player> findAll();
    List<Player> findByTeamId(int teamId);
    List<Player> findFieldedPlayersByTeamId(int teamId);
}
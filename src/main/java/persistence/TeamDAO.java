package persistence;

import model.Team;

import java.util.List;

public interface TeamDAO {
    void insert(Team team);
    void update(Team team);
    void delete(int id);
    Team findById(int id);
    List<Team> findAll();
    Team findByName(String name);
}
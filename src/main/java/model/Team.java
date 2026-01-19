package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Team {
    private int id;
    private String name;
    private String baseLocation;
    private String coachName;
    private List<Player> players;

    // Construtores
    public Team() {
        this.players = new ArrayList<>();
    }

    public Team(String name, String baseLocation, String coachName) {
        this.name = name;
        this.baseLocation = baseLocation;
        this.coachName = coachName;
        this.players = new ArrayList<>();
    }

    public Team(int id, String name, String baseLocation, String coachName) {
        this.id = id;
        this.name = name;
        this.baseLocation = baseLocation;
        this.coachName = coachName;
        this.players = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBaseLocation() { return baseLocation; }
    public void setBaseLocation(String baseLocation) { this.baseLocation = baseLocation; }

    public String getCoachName() { return coachName; }
    public void setCoachName(String coachName) { this.coachName = coachName; }

    public List<Player> getPlayers() { return new ArrayList<>(players); }
    public void setPlayers(List<Player> players) { this.players = new ArrayList<>(players); }

    // Métodos de negócio
    public void addPlayer(Player player) {
        if (player != null && !players.contains(player)) {
            players.add(player);
            player.setTeamId(this.id);
        }
    }

    public void removePlayer(Player player) {
        if (player != null) {
            players.remove(player);
            player.setTeamId(0);
        }
    }

    public void substitute(Player substitute, Player starter) {
        if (substitute != null && starter != null &&
                players.contains(substitute) && players.contains(starter)) {
            substitute.setFielded(true);
            starter.setFielded(false);
        }
    }

    public void setCaptain(Player captain) {
        if (captain != null && players.contains(captain)) {
            // Lógica para definir capitão (pode ser implementada com um campo adicional)
            System.out.println(captain.getName() + " foi definido como capitão do time " + this.name);
        }
    }

    public List<Player> getFieldedPlayers() {
        return players.stream()
                .filter(Player::isFielded)
                .collect(Collectors.toList());
    }

    public List<Player> getOutfieldedPlayers() {
        return players.stream()
                .filter(player -> !player.isFielded())
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return String.format("model.Team{id=%d, name='%s', baseLocation='%s', coachName='%s', players=%d}",
                id, name, baseLocation, coachName, players.size());
    }
}
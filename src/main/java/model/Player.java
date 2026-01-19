package model;

import java.util.Objects;


public class Player {
    private int id;
    private String name;
    private int number;
    private String position;
    private boolean isFielded;
    private int teamId;

    // Construtores
    public Player() {}

    public Player(String name, int number, String position, boolean isFielded) {
        this.name = name;
        this.number = number;
        this.position = position;
        this.isFielded = isFielded;
    }

    public Player(int id, String name, int number, String position, boolean isFielded, int teamId) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.position = position;
        this.isFielded = isFielded;
        this.teamId = teamId;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public boolean isFielded() { return isFielded; }
    public void setFielded(boolean fielded) { isFielded = fielded; }

    public int getTeamId() { return teamId; }
    public void setTeamId(int teamId) { this.teamId = teamId; }

    @Override
    public String toString() {
        return String.format("model.Player{id=%d, name='%s', number=%d, position='%s', isFielded=%s}",
                id, name, number, position, isFielded);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return id == player.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
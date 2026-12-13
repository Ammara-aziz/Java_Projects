package PracticeTask2;

public class Player {
    private String name;
    private String role; // Batsman, Bowler, All-rounder
    public Player(String name, String role) {
        this.name = name;
        this.role = role;
    }
    public String toString() {
        return name + " (" + role + ")";
    }
}

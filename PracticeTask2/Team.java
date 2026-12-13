package PracticeTask2;

import java.util.ArrayList;
public class Team {
    private String teamName;
    private ArrayList<Player> players = new ArrayList<>();
    public Team(String teamName) {
        this.teamName = teamName;
    }
    public void addPlayer(Player p) {
        players.add(p);
    }
    public void showTeam() {
        System.out.println("Team: " + teamName);
        for (Player p : players) {
            System.out.println(" - " + p);
        }
    }
}

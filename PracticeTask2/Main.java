package PracticeTask2;

import PracticeTask1.Doctor;
import PracticeTask1.Patient;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Babar", "Batsman");
        Player p2 = new Player("Shaheen", "Bowler");
        Player p3 = new Player("Shadab", "All-rounder");
        Team lahore = new Team("Lahore Lions");
        lahore.addPlayer(p1);
        lahore.addPlayer(p2);
        Team karachi = new Team("Karachi Kings");
        karachi.addPlayer(p3);
        karachi.addPlayer(p2); // same player in another team
        lahore.showTeam();
        karachi.showTeam();
        lahore = null; // team dissolved
        System.out.println("After dissolving Lahore Lions, player still exists: " + p1);
    }
}

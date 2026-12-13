package PracticeTask1;

import PracticeTask1.Doctor;
import PracticeTask1.Patient;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Sara", 22);
        Patient p2 = new Patient("Hamza", 35);

        Doctor d1 = new Doctor("Imran", "Cardiologist");
        Doctor d2 = new Doctor("Ayesha", "Dermatologist");

        d1.examine(p1);
        d2.examine(p1); // same patient, different doctor
        d1.examine(p2);
    }
}
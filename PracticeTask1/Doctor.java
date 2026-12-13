package PracticeTask1;

public class Doctor {
    private String name;
    private String specialization;

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public void examine(Patient p) {
        System.out.println("Dr. " + name + '('  + specialization + ")" +"is examining " + p.getName() + ", age " + p.getAge());
    }
}
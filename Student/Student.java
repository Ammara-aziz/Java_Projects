public class Student {
    private String name;
    private static String campus = "Johar Town";
    private static int count = 0;

    public Student(String name) {
        this.name = name;
        count++;
    }

    public void setCampus(String campus) {
        Student.campus = campus;
    }

    public void show() {
        System.out.println(name + " | " + campus + " | count = " + count);
    }
}

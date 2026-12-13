
import java.util.ArrayList;
import java.util.Scanner;

public class A3_NameList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n1) Add name");
            System.out.println("2) Remove name");
            System.out.println("3) Search name");
            System.out.println("4) Display all");
            System.out.println("5) Exit");

            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String addName = sc.nextLine();

                    names.add(addName);
                    System.out.println("Added.");
                    break;

                case 2:
                    System.out.print("Name: ");
                    String removeName = sc.nextLine();

                    if (names.remove(removeName)) {
                        System.out.println("Removed.");
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 3:
                    System.out.print("Name: ");
                    String searchName = sc.nextLine();

                    if (names.contains(searchName)) {
                        System.out.println("Found.");
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 4:
                    System.out.println("Names: " + names);
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}

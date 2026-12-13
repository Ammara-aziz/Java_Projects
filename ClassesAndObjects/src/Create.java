import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Create {
    public static  Scanner sc = new Scanner(System.in);
    public static void main(String [] args){
        System.out.println("Name file you want to create");
        String fileName = sc.nextLine();
        File f = new File(fileName);
        try {
            if (!f.exists()) {
                f.createNewFile();
            } else {
                System.out.println("File with this name Exists Already ");
                System.out.println("if Want to make Changes \nEnter 1 to Append Data\nEnter 2 to Update Data");
                int choice = sc.nextInt();
                if (choice == 1) {
                    BufferedWriter bw = new BufferedWriter(new FileWriter(fileName,true));
                    System.out.println("Enter Data you want to Add on");
                    String newData = sc.nextLine();
                    bw.write(newData);
                } else if (choice == 2 ) {

                }
            }
        }catch(IOException e) {
            System.err.println("An Error Occured "+ e.getMessage());
        }
    }
}

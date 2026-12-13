import java.util.ArrayList;
import java.io.FileReader;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;

public class Library_Management_System {

    public ArrayList<String> Records = new ArrayList<>();  //Student Name (0) - Student ID (1) - Book Issued Name (2) - Book Issued Serial No (3) - Issued Date (4) - Estimated Return Date (5)
    public ArrayList<String> Books = new ArrayList<>(); //Book Name (0) - Book Serial No (1) - Issued(true/false) (2)

    public String Load_Data(){

        String message = "";

        try{

            Scanner reader = new Scanner(new FileReader("Books.txt"));
            while(reader.hasNextLine()){

                Books.add(reader.nextLine().toLowerCase());

            }

            reader.close();

            Scanner Records_Reader = new Scanner(new FileReader("Records.txt"));
            while(Records_Reader.hasNextLine()){

                Records.add(Records_Reader.nextLine().toLowerCase());

            }

            Records_Reader.close();

            message = "Successfully Loaded Data.";

        }catch(FileNotFoundException fnfe){

            message = "There Was An Issue Loading Data From File.";

        }catch(Exception e){

            message = "Unexpected Error Occurred During the Loading of Data.";

        }

        return message;

    }

    public String Add_Book(String Book_Name, String Serial_No){

        String message = "";
        boolean added = true;

        for(String book : Books){

            String[] detail = book.split(",");
            if(detail[0].equals((Book_Name.toLowerCase())) && detail[1].equals(Serial_No.toLowerCase())){

                added = false;
                message = "Book Already Exists.";
                break;

            }

        }

        if(added){

            String book = Book_Name + "," + Serial_No + ",false";
            Books.add(book.toLowerCase());
            boolean updated = Update_Books();

            if(updated){

                message = "Book Successfully Added To Library.";

            }else{

                message = "An Error Occurred While Updating the Books.";

            }

        }

        return message;

    }

    public boolean Update_Books(){

        boolean updated = true;

        try{

            BufferedWriter writer = new BufferedWriter(new FileWriter("Books.txt"));
            for(String book : Books){

                writer.write(book.toLowerCase());
                writer.newLine();

            }

            writer.close();

        }catch(FileNotFoundException fnfe){

            updated = false;

        }catch(Exception e){

            updated = false;

        }

        return updated;

    }

    public boolean Update_Records(){

        boolean updated = true;

        try{

            BufferedWriter writer = new BufferedWriter(new FileWriter("Records.txt"));
            for(String Record : Records){

                writer.write(Record.toLowerCase());
                writer.newLine();

            }

            writer.close();

        }catch(FileNotFoundException fnfe){

            updated = false;

        }catch(Exception e){

            updated = false;

        }

        return updated;

    }

    public String Issue_Book(String Student_Name, String Student_ID, String Book_Name, String Serial_No, String Issue_Date, String Expected_Date){

        String message = "";

        boolean found = Book_Found(Book_Name, Serial_No);

        if(found){

            boolean Available = Check_Availability(Book_Name, Serial_No);

            if(Available){

                String Record = Student_Name + "," + Student_ID + "," + Book_Name + "," + Serial_No + "," + Issue_Date + "," + Expected_Date;
                Records.add(Record.toLowerCase());
                boolean updated = Update_Records();

                if(updated){

                    message = "Book Issued Successfully!";
                    Change_Status_To_True(Book_Name, Serial_No);

                }else{

                    message = " There Was An Error During The Issue Of The Book.";

                }

            }else{

                message = "This Book is Currently Issued to Another Student.";

            }

        }else{

            message = "Book NOt Available In Library.";

        }

        return message;
    }

    public boolean Book_Found(String Book_Name, String Serial_No){

        boolean available = false;

        for(String book : Books){

            String[] details = book.split(",");
            if(details[0].equals(Book_Name.toLowerCase()) && details[1].equals(Serial_No.toLowerCase())){

                available = true;
                break;

            }

        }

        return available;

    }

    public boolean Check_Availability(String Book_Name, String Serial_No){

        boolean available = false;

        for(String book : Books){

            String[] details = book.split(",");
            if(details[0].equals(Book_Name.toLowerCase()) && details[1].equals(Serial_No.toLowerCase()) && details[2].equals("false")){

                available = true;
                break;

            }

        }

        return available;

    }

    public void Change_Status_To_True(String Book_Name, String Serial_No){

        String book = Book_Name + "," + Serial_No + ",false";
        Books.remove(book.toLowerCase());
        book = Book_Name + "," + Serial_No + ",true";
        Books.add(book.toLowerCase());
        Update_Books();

    }

    public void Change_Status_To_False(String Book_Name, String Serial_No){

        String book = Book_Name + "," + Serial_No + ",true";
        Books.remove(book.toLowerCase());
        book = Book_Name + "," + Serial_No + ",false";
        Books.add(book.toLowerCase());
        Update_Books();

    }

    public String Return_Book(String Student_Name, String Student_ID, String Book_Name, String Serial_No, String Current_Date){

        String message = "";

        int check = Check_Issued(Student_Name, Student_ID, Book_Name, Serial_No);

        if(check == -1){

            message = "Such Record Does Not Exists!";

        }else{

            String[] record = (Records.get(check)).split(",");

            double fine = Calculate_Fine(record[5], Current_Date);

            Records.remove(check);
            boolean updated = Update_Records();

            if(updated){

                Change_Status_To_False(Book_Name, Serial_No);

                if(fine == 0.0){

                    message = "Book Returned Successfully Within The Time Limit.";

                }else{

                    message = "Book Returned.\nPayable Fine = Rs." + String.valueOf(fine);

                }

            }

        }

        return message;

    }

    public int Check_Issued(String Student_Name, String Student_ID, String Book_Name, String Serial_No){

        int index = -1;

        for(int i = 0; i < Records.size(); i++){

            String[] record = (Records.get(i)).split(",");

            if(record[0].equals(Student_Name.toLowerCase()) && record[1].equals(Student_ID.toLowerCase()) && record[2].equals(Book_Name.toLowerCase()) && record[3].equals(Serial_No.toLowerCase())){

                index = i;
                break;

            }

        }

        return index;

    }

    public double Calculate_Fine(String Expected_Date, String Current_Date){

        double fine = 0.0;

        String[] Expected = Expected_Date.split("-");
        int expected_Days = (Integer.parseInt(Expected[0])) + (30 * (Integer.parseInt(Expected[1])));

        String[] Current = Current_Date.split("-");
        int current_Days = (Integer.parseInt(Current[0])) + (30 * (Integer.parseInt(Current[1])));

        if(current_Days > expected_Days){

            int days_Delayed = current_Days - expected_Days;
            fine = days_Delayed * 20;

        }

        return fine;

    }

    public String Search_Book(String Book_Name, String Serial_No){

        String message = "Not Available.";

        boolean found = false;

        for(String book : Books){

            String[] details = book.split(",");
            if(details[0].equals(Book_Name.toLowerCase()) && details[1].equals(Serial_No.toLowerCase())){

                found = true;
                message = "Available.";
                break;

            }

        }

        return message;

    }

    public String[][] Return_Records(){

        String[][] records = new String[Records.size()][6];

        for(int i = 0; i < Records.size(); i++){

            String[] r = Records.get(i).split(",");

            for(int j = 0; j < r.length;j++){

                records[i][j] = r[j];

            }

        }

        return records;

    }

}
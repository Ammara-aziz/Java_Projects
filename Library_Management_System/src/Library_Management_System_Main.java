import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Library_Management_System_Main {

    public final Library_Management_System system = new Library_Management_System();

    public void main(String[] args){

        system.Load_Data();
        Display_Menu();

    }

    public void Display_Menu(){

        //Colors
        Color LIGHT_TEAL = new Color(202, 214, 226);
        Color LIGHT_YELLOW = new Color(242, 231, 186);
        Color LIGHT_VIVID_PINK = new Color(249, 141, 173);
        Color RED = new Color(214, 34, 71);
        Color TAUPE = new Color(61, 53, 42);

        //Fonts
        Font TIMES_NEW_ROMAN_BOLD  = new Font("Times New Roman", Font.BOLD, 30);
        Font TIMES_NEW_ROMAN_PLAIN  = new Font("Times New Roman", Font.PLAIN, 25);
        Font COURIER_NEW_BOLD = new Font("Courier New", Font.BOLD, 15);
        Font COURIER_NEW_PLAIN = new Font("Courier New", Font.PLAIN, 15);

        //Border
        Border LINE_BORDER = BorderFactory.createLineBorder(LIGHT_VIVID_PINK, 2, true);


        //Main Menu

        JFrame Main_Menu = new JFrame("Main Menu");
        Main_Menu.setSize(500, 500);
        Main_Menu.getContentPane().setBackground(LIGHT_TEAL);
        Main_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
        Main_Menu.setLocationRelativeTo(null);
        Main_Menu.setLayout(null);

        JLabel library = new JLabel("Library");
        library.setBounds(190, 20, 120, 35);
        library.setForeground(TAUPE);
        library.setFont(TIMES_NEW_ROMAN_BOLD);
        Main_Menu.add(library);

        JLabel addBook = new JLabel("Add Book:");
        addBook.setBounds(120, 100, 150, 20);
        addBook.setForeground(TAUPE);
        addBook.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(addBook);

        JButton addBook_btn = new JButton("Add");
        addBook_btn.setBounds(260, 98, 100, 20);
        addBook_btn.setFont(COURIER_NEW_PLAIN);
        addBook_btn.setForeground(TAUPE);
        addBook_btn.setBackground(LIGHT_YELLOW);
        addBook_btn.setBorder(LINE_BORDER);
        Main_Menu.add(addBook_btn);

        JLabel searchBook = new JLabel("Search Book:");
        searchBook.setBounds(120, 150, 150, 20);
        searchBook.setForeground(TAUPE);
        searchBook.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(searchBook);

        JButton searchBook_btn = new JButton("Search");
        searchBook_btn.setBounds(260, 148, 100, 20);
        searchBook_btn.setFont(COURIER_NEW_PLAIN);
        searchBook_btn.setForeground(TAUPE);
        searchBook_btn.setBackground(LIGHT_YELLOW);
        searchBook_btn.setBorder(LINE_BORDER);
        Main_Menu.add(searchBook_btn);

        JLabel issueBook = new JLabel("Issue Book:");
        issueBook.setBounds(120, 200, 150, 20);
        issueBook.setForeground(TAUPE);
        issueBook.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(issueBook);

        JButton issueBook_btn = new JButton("Issue");
        issueBook_btn.setBounds(260, 198, 100, 20);
        issueBook_btn.setFont(COURIER_NEW_PLAIN);
        issueBook_btn.setForeground(TAUPE);
        issueBook_btn.setBackground(LIGHT_YELLOW);
        issueBook_btn.setBorder(LINE_BORDER);
        Main_Menu.add(issueBook_btn);

        JLabel returnBook = new JLabel("Return Book:");
        returnBook.setBounds(120, 250, 150, 20);
        returnBook.setForeground(TAUPE);
        returnBook.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(returnBook);

        JButton returnBook_btn = new JButton("Return");
        returnBook_btn.setBounds(260, 248, 100, 20);
        returnBook_btn.setFont(COURIER_NEW_PLAIN);
        returnBook_btn.setForeground(TAUPE);
        returnBook_btn.setBackground(LIGHT_YELLOW);
        returnBook_btn.setBorder(LINE_BORDER);
        Main_Menu.add(returnBook_btn);

        JLabel displayData = new JLabel("Display Data:");
        displayData.setBounds(120, 300, 150, 20);
        displayData.setForeground(TAUPE);
        displayData.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(displayData);

        JButton displayData_btn = new JButton("Display");
        displayData_btn.setBounds(260, 298, 100, 20);
        displayData_btn.setFont(COURIER_NEW_PLAIN);
        displayData_btn.setForeground(TAUPE);
        displayData_btn.setBackground(LIGHT_YELLOW);
        displayData_btn.setBorder(LINE_BORDER);
        Main_Menu.add(displayData_btn);

        JLabel exit = new JLabel("Exit:");
        exit.setBounds(120, 350, 150, 20);
        exit.setForeground(TAUPE);
        exit.setFont(COURIER_NEW_BOLD);
        Main_Menu.add(exit);

        JButton exit_btn = new JButton("Exit");
        exit_btn.setBounds(260, 348, 100, 20);
        exit_btn.setFont(COURIER_NEW_PLAIN);
        exit_btn.setForeground(TAUPE);
        exit_btn.setBackground(LIGHT_YELLOW);
        exit_btn.setBorder(LINE_BORDER);
        Main_Menu.add(exit_btn);

        Main_Menu.setVisible(true);

        //Add Book Menu

        JFrame addBook_Menu = new JFrame("Add Book");
        addBook_Menu.setSize(300, 300);
        addBook_Menu.getContentPane().setBackground(LIGHT_TEAL);
        addBook_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
        addBook_Menu.setLocationRelativeTo(null);
        addBook_Menu.setLayout(null);

        JLabel addBook_Menu_title = new JLabel("Add Book");
        addBook_Menu_title.setBounds(80, 20, 140, 35);
        addBook_Menu_title.setForeground(TAUPE);
        addBook_Menu_title.setFont(TIMES_NEW_ROMAN_BOLD);
        addBook_Menu.add(addBook_Menu_title);

        JLabel addBook_bookName = new JLabel("Book Name:");
        addBook_bookName.setBounds(40, 100, 150, 20);
        addBook_bookName.setForeground(TAUPE);
        addBook_bookName.setFont(COURIER_NEW_BOLD);
        addBook_Menu.add(addBook_bookName);

        JTextField addBook_bookName_txt = new JTextField();
        addBook_bookName_txt.setBounds(150, 98, 100, 20);
        addBook_bookName_txt.setFont(COURIER_NEW_PLAIN);
        addBook_bookName_txt.setForeground(RED);
        addBook_bookName_txt.setBackground(LIGHT_YELLOW);
        addBook_bookName_txt.setBorder(LINE_BORDER);
        addBook_Menu.add(addBook_bookName_txt);

        JLabel addBook_serialNo = new JLabel("Serial No:");
        addBook_serialNo.setBounds(40, 150, 150, 20);
        addBook_serialNo.setForeground(TAUPE);
        addBook_serialNo.setFont(COURIER_NEW_BOLD);
        addBook_Menu.add(addBook_serialNo);

        JTextField addBook_serialNo_txt = new JTextField();
        addBook_serialNo_txt.setBounds(150, 148, 100, 20);
        addBook_serialNo_txt.setFont(COURIER_NEW_PLAIN);
        addBook_serialNo_txt.setForeground(RED);
        addBook_serialNo_txt.setBackground(LIGHT_YELLOW);
        addBook_serialNo_txt.setBorder(LINE_BORDER);
        addBook_Menu.add(addBook_serialNo_txt);

        JButton addBook_Add_btn = new JButton("Add");
        addBook_Add_btn.setBounds(80, 200, 100, 20);
        addBook_Add_btn.setFont(COURIER_NEW_PLAIN);
        addBook_Add_btn.setForeground(TAUPE);
        addBook_Add_btn.setBackground(LIGHT_YELLOW);
        addBook_Add_btn.setBorder(LINE_BORDER);
        addBook_Menu.add(addBook_Add_btn);

        JButton addBook_home_btn = new JButton("Home");
        addBook_home_btn.setBounds(80, 230, 100, 20);
        addBook_home_btn.setFont(COURIER_NEW_PLAIN);
        addBook_home_btn.setForeground(TAUPE);
        addBook_home_btn.setBackground(LIGHT_YELLOW);
        addBook_home_btn.setBorder(LINE_BORDER);
        addBook_Menu.add(addBook_home_btn);

        addBook_Menu.setVisible(false);

        //Search Book

        JFrame searchBook_Menu = new JFrame("Search Book");
        searchBook_Menu.setSize(300, 300);
        searchBook_Menu.getContentPane().setBackground(LIGHT_TEAL);
        searchBook_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
        searchBook_Menu.setLocationRelativeTo(null);
        searchBook_Menu.setLayout(null);

        JLabel searchBook_Menu_title = new JLabel("Search Book");
        searchBook_Menu_title.setBounds(55, 20, 190, 35);
        searchBook_Menu_title.setForeground(TAUPE);
        searchBook_Menu_title.setFont(TIMES_NEW_ROMAN_BOLD);
        searchBook_Menu.add(searchBook_Menu_title);

        JLabel searchBook_bookName = new JLabel("Book Name:");
        searchBook_bookName.setBounds(40, 100, 150, 20);
        searchBook_bookName.setForeground(TAUPE);
        searchBook_bookName.setFont(COURIER_NEW_BOLD);
        searchBook_Menu.add(searchBook_bookName);

        JTextField searchBook_bookName_txt = new JTextField();
        searchBook_bookName_txt.setBounds(150, 98, 100, 20);
        searchBook_bookName_txt.setFont(COURIER_NEW_PLAIN);
        searchBook_bookName_txt.setForeground(RED);
        searchBook_bookName_txt.setBackground(LIGHT_YELLOW);
        searchBook_bookName_txt.setBorder(LINE_BORDER);
        searchBook_Menu.add(searchBook_bookName_txt);

        JLabel searchBook_serialNo = new JLabel("Serial No:");
        searchBook_serialNo.setBounds(40, 150, 150, 20);
        searchBook_serialNo.setForeground(TAUPE);
        searchBook_serialNo.setFont(COURIER_NEW_BOLD);
        searchBook_Menu.add(searchBook_serialNo);

        JTextField searchBook_serialNo_txt = new JTextField();
        searchBook_serialNo_txt.setBounds(150, 148, 100, 20);
        searchBook_serialNo_txt.setFont(COURIER_NEW_PLAIN);
        searchBook_serialNo_txt.setForeground(RED);
        searchBook_serialNo_txt.setBackground(LIGHT_YELLOW);
        searchBook_serialNo_txt.setBorder(LINE_BORDER);
        searchBook_Menu.add(searchBook_serialNo_txt);

        JButton searchBook_search_btn = new JButton("Search");
        searchBook_search_btn.setBounds(80, 200, 100, 20);
        searchBook_search_btn.setFont(COURIER_NEW_PLAIN);
        searchBook_search_btn.setForeground(TAUPE);
        searchBook_search_btn.setBackground(LIGHT_YELLOW);
        searchBook_search_btn.setBorder(LINE_BORDER);
        searchBook_Menu.add(searchBook_search_btn);

        JButton searchBook_home_btn = new JButton("Home");
        searchBook_home_btn.setBounds(80, 230, 100, 20);
        searchBook_home_btn.setFont(COURIER_NEW_PLAIN);
        searchBook_home_btn.setForeground(TAUPE);
        searchBook_home_btn.setBackground(LIGHT_YELLOW);
        searchBook_home_btn.setBorder(LINE_BORDER);
        searchBook_Menu.add(searchBook_home_btn);

        searchBook_Menu.setVisible(false);

        //Issue Book

        JFrame issueBook_Menu = new JFrame("Issue Book");
        issueBook_Menu.setSize(500, 500);
        issueBook_Menu.getContentPane().setBackground(LIGHT_TEAL);
        issueBook_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
        issueBook_Menu.setLocationRelativeTo(null);
        issueBook_Menu.setLayout(null);

        JLabel issueBook_Menu_title = new JLabel("Issue Book");
        issueBook_Menu_title.setBounds(165, 20, 170, 35);
        issueBook_Menu_title.setForeground(TAUPE);
        issueBook_Menu_title.setFont(TIMES_NEW_ROMAN_BOLD);
        issueBook_Menu.add(issueBook_Menu_title);

        JLabel issueBook_Menu_title_StudentInfo = new JLabel("Student Info");
        issueBook_Menu_title_StudentInfo.setBounds(20, 60, 210, 30);
        issueBook_Menu_title_StudentInfo.setForeground(TAUPE);
        issueBook_Menu_title_StudentInfo.setFont(TIMES_NEW_ROMAN_PLAIN);
        issueBook_Menu.add(issueBook_Menu_title_StudentInfo);

        JLabel issueBook_StudentName = new JLabel("Student Name:");
        issueBook_StudentName.setBounds(80, 100, 210, 20);
        issueBook_StudentName.setForeground(TAUPE);
        issueBook_StudentName.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_StudentName);

        JTextField issueBook_StudentName_txt = new JTextField();
        issueBook_StudentName_txt.setBounds(240, 98, 150, 20);
        issueBook_StudentName_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_StudentName_txt.setForeground(RED);
        issueBook_StudentName_txt.setBackground(LIGHT_YELLOW);
        issueBook_StudentName_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_StudentName_txt);

        JLabel issueBook_StudentID = new JLabel("Student ID:");
        issueBook_StudentID.setBounds(80, 130, 210, 20);
        issueBook_StudentID.setForeground(TAUPE);
        issueBook_StudentID.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_StudentID);

        JTextField issueBook_StudentID_txt = new JTextField();
        issueBook_StudentID_txt.setBounds(240, 128, 150, 20);
        issueBook_StudentID_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_StudentID_txt.setForeground(RED);
        issueBook_StudentID_txt.setBackground(LIGHT_YELLOW);
        issueBook_StudentID_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_StudentID_txt);

        JLabel issueBook_Menu_title_BookInfo = new JLabel("Book Info");
        issueBook_Menu_title_BookInfo.setBounds(20, 160, 210, 30);
        issueBook_Menu_title_BookInfo.setForeground(TAUPE);
        issueBook_Menu_title_BookInfo.setFont(TIMES_NEW_ROMAN_PLAIN);
        issueBook_Menu.add(issueBook_Menu_title_BookInfo);

        JLabel issueBook_BookName = new JLabel("Book Name:");
        issueBook_BookName.setBounds(80, 200, 210, 20);
        issueBook_BookName.setForeground(TAUPE);
        issueBook_BookName.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_BookName);

        JTextField issueBook_BookName_txt = new JTextField();
        issueBook_BookName_txt.setBounds(240, 198, 150, 20);
        issueBook_BookName_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_BookName_txt.setForeground(RED);
        issueBook_BookName_txt.setBackground(LIGHT_YELLOW);
        issueBook_BookName_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_BookName_txt);

        JLabel issueBook_SerialNo = new JLabel("Serial No:");
        issueBook_SerialNo.setBounds(80, 230, 210, 20);
        issueBook_SerialNo.setForeground(TAUPE);
        issueBook_SerialNo.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_SerialNo);

        JTextField issueBook_SerialNo_txt = new JTextField();
        issueBook_SerialNo_txt.setBounds(240, 228, 150, 20);
        issueBook_SerialNo_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_SerialNo_txt.setForeground(RED);
        issueBook_SerialNo_txt.setBackground(LIGHT_YELLOW);
        issueBook_SerialNo_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_SerialNo_txt);

        JLabel issueBook_Menu_title_Details = new JLabel("Details");
        issueBook_Menu_title_Details.setBounds(20, 260, 210, 30);
        issueBook_Menu_title_Details.setForeground(TAUPE);
        issueBook_Menu_title_Details.setFont(TIMES_NEW_ROMAN_PLAIN);
        issueBook_Menu.add(issueBook_Menu_title_Details);

        JLabel issueBook_IssueDate= new JLabel("Issue Date:");
        issueBook_IssueDate.setBounds(80, 300, 300, 20);
        issueBook_IssueDate.setForeground(TAUPE);
        issueBook_IssueDate.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_IssueDate);

        JTextField issueBook_IssueDate_txt = new JTextField();
        issueBook_IssueDate_txt.setText("DD-MM-YYYY");
        issueBook_IssueDate_txt.setBounds(240, 298, 150, 20);
        issueBook_IssueDate_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_IssueDate_txt.setForeground(RED);
        issueBook_IssueDate_txt.setBackground(LIGHT_YELLOW);
        issueBook_IssueDate_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_IssueDate_txt);

        JLabel issueBook_ReturnDate = new JLabel("Return Date:");
        issueBook_ReturnDate.setBounds(80, 330, 210, 20);
        issueBook_ReturnDate.setForeground(TAUPE);
        issueBook_ReturnDate.setFont(COURIER_NEW_BOLD);
        issueBook_Menu.add(issueBook_ReturnDate);

        JTextField issueBook_ReturnDate_txt = new JTextField();
        issueBook_ReturnDate_txt.setText("DD-MM-YYYY");
        issueBook_ReturnDate_txt.setBounds(240, 328, 150, 20);
        issueBook_ReturnDate_txt.setFont(COURIER_NEW_PLAIN);
        issueBook_ReturnDate_txt.setForeground(RED);
        issueBook_ReturnDate_txt.setBackground(LIGHT_YELLOW);
        issueBook_ReturnDate_txt.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_ReturnDate_txt);

        JButton issueBook_issue_btn = new JButton("Issue");
        issueBook_issue_btn.setBounds(80, 390, 150, 20);
        issueBook_issue_btn.setFont(COURIER_NEW_PLAIN);
        issueBook_issue_btn.setForeground(TAUPE);
        issueBook_issue_btn.setBackground(LIGHT_YELLOW);
        issueBook_issue_btn.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_issue_btn);

        JButton issueBook_clear_btn = new JButton("Clear");
        issueBook_clear_btn.setBounds(240, 390, 150, 20);
        issueBook_clear_btn.setFont(COURIER_NEW_PLAIN);
        issueBook_clear_btn.setForeground(TAUPE);
        issueBook_clear_btn.setBackground(LIGHT_YELLOW);
        issueBook_clear_btn.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_clear_btn);

        JButton issueBook_home_btn = new JButton("Home");
        issueBook_home_btn.setBounds(200, 420, 100, 20);
        issueBook_home_btn.setFont(COURIER_NEW_PLAIN);
        issueBook_home_btn.setForeground(TAUPE);
        issueBook_home_btn.setBackground(LIGHT_YELLOW);
        issueBook_home_btn.setBorder(LINE_BORDER);
        issueBook_Menu.add(issueBook_home_btn);

        issueBook_Menu.setVisible(false);

        //Return Book

        JFrame ReturnBook_Menu = new JFrame("Return Book");
        ReturnBook_Menu.setSize(500, 500);
        ReturnBook_Menu.getContentPane().setBackground(LIGHT_TEAL);
        ReturnBook_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
        ReturnBook_Menu.setLocationRelativeTo(null);
        ReturnBook_Menu.setLayout(null);

        JLabel ReturnBook_Menu_title = new JLabel("Return Book");
        ReturnBook_Menu_title.setBounds(155, 20, 190, 35);
        ReturnBook_Menu_title.setForeground(TAUPE);
        ReturnBook_Menu_title.setFont(TIMES_NEW_ROMAN_BOLD);
        ReturnBook_Menu.add(ReturnBook_Menu_title);

        JLabel ReturnBook_Menu_title_StudentInfo = new JLabel("Student Info");
        ReturnBook_Menu_title_StudentInfo.setBounds(20, 60, 210, 30);
        ReturnBook_Menu_title_StudentInfo.setForeground(TAUPE);
        ReturnBook_Menu_title_StudentInfo.setFont(TIMES_NEW_ROMAN_PLAIN);
        ReturnBook_Menu.add(ReturnBook_Menu_title_StudentInfo);

        JLabel ReturnBook_StudentName = new JLabel("Student Name:");
        ReturnBook_StudentName.setBounds(80, 100, 210, 20);
        ReturnBook_StudentName.setForeground(TAUPE);
        ReturnBook_StudentName.setFont(COURIER_NEW_BOLD);
        ReturnBook_Menu.add(ReturnBook_StudentName);

        JTextField ReturnBook_StudentName_txt = new JTextField();
        ReturnBook_StudentName_txt.setBounds(240, 98, 150, 20);
        ReturnBook_StudentName_txt.setFont(COURIER_NEW_PLAIN);
        ReturnBook_StudentName_txt.setForeground(RED);
        ReturnBook_StudentName_txt.setBackground(LIGHT_YELLOW);
        ReturnBook_StudentName_txt.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_StudentName_txt);

        JLabel ReturnBook_StudentID = new JLabel("Student ID:");
        ReturnBook_StudentID.setBounds(80, 130, 210, 20);
        ReturnBook_StudentID.setForeground(TAUPE);
        ReturnBook_StudentID.setFont(COURIER_NEW_BOLD);
        ReturnBook_Menu.add(ReturnBook_StudentID);

        JTextField ReturnBook_StudentID_txt = new JTextField();
        ReturnBook_StudentID_txt.setBounds(240, 128, 150, 20);
        ReturnBook_StudentID_txt.setFont(COURIER_NEW_PLAIN);
        ReturnBook_StudentID_txt.setForeground(RED);
        ReturnBook_StudentID_txt.setBackground(LIGHT_YELLOW);
        ReturnBook_StudentID_txt.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_StudentID_txt);

        JLabel ReturnBook_Menu_title_BookInfo = new JLabel("Book Info");
        ReturnBook_Menu_title_BookInfo.setBounds(20, 160, 210, 30);
        ReturnBook_Menu_title_BookInfo.setForeground(TAUPE);
        ReturnBook_Menu_title_BookInfo.setFont(TIMES_NEW_ROMAN_PLAIN);
        ReturnBook_Menu.add(ReturnBook_Menu_title_BookInfo);

        JLabel ReturnBook_BookName = new JLabel("Book Name:");
        ReturnBook_BookName.setBounds(80, 200, 210, 20);
        ReturnBook_BookName.setForeground(TAUPE);
        ReturnBook_BookName.setFont(COURIER_NEW_BOLD);
        ReturnBook_Menu.add(ReturnBook_BookName);

        JTextField ReturnBook_BookName_txt = new JTextField();
        ReturnBook_BookName_txt.setBounds(240, 198, 150, 20);
        ReturnBook_BookName_txt.setFont(COURIER_NEW_PLAIN);
        ReturnBook_BookName_txt.setForeground(RED);
        ReturnBook_BookName_txt.setBackground(LIGHT_YELLOW);
        ReturnBook_BookName_txt.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_BookName_txt);

        JLabel ReturnBook_SerialNo = new JLabel("Serial No:");
        ReturnBook_SerialNo.setBounds(80, 230, 210, 20);
        ReturnBook_SerialNo.setForeground(TAUPE);
        ReturnBook_SerialNo.setFont(COURIER_NEW_BOLD);
        ReturnBook_Menu.add(ReturnBook_SerialNo);

        JTextField ReturnBook_SerialNo_txt = new JTextField();
        ReturnBook_SerialNo_txt.setBounds(240, 228, 150, 20);
        ReturnBook_SerialNo_txt.setFont(COURIER_NEW_PLAIN);
        ReturnBook_SerialNo_txt.setForeground(RED);
        ReturnBook_SerialNo_txt.setBackground(LIGHT_YELLOW);
        ReturnBook_SerialNo_txt.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_SerialNo_txt);

        JLabel ReturnBook_Menu_title_Details = new JLabel("Details");
        ReturnBook_Menu_title_Details.setBounds(20, 260, 210, 30);
        ReturnBook_Menu_title_Details.setForeground(TAUPE);
        ReturnBook_Menu_title_Details.setFont(TIMES_NEW_ROMAN_PLAIN);
        ReturnBook_Menu.add(ReturnBook_Menu_title_Details);

        JLabel ReturnBook_CurrentDate= new JLabel("Current Date:");
        ReturnBook_CurrentDate.setBounds(80, 300, 300, 20);
        ReturnBook_CurrentDate.setForeground(TAUPE);
        ReturnBook_CurrentDate.setFont(COURIER_NEW_BOLD);
        ReturnBook_Menu.add(ReturnBook_CurrentDate);

        JTextField ReturnBook_CurrentDate_txt = new JTextField();
        ReturnBook_CurrentDate_txt.setText("DD-MM-YYYY");
        ReturnBook_CurrentDate_txt.setBounds(240, 298, 150, 20);
        ReturnBook_CurrentDate_txt.setFont(COURIER_NEW_PLAIN);
        ReturnBook_CurrentDate_txt.setForeground(RED);
        ReturnBook_CurrentDate_txt.setBackground(LIGHT_YELLOW);
        ReturnBook_CurrentDate_txt.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_CurrentDate_txt);

        JButton ReturnBook_return_btn = new JButton("Return");
        ReturnBook_return_btn.setBounds(80, 350, 150, 20);
        ReturnBook_return_btn.setFont(COURIER_NEW_PLAIN);
        ReturnBook_return_btn.setForeground(TAUPE);
        ReturnBook_return_btn.setBackground(LIGHT_YELLOW);
        ReturnBook_return_btn.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_return_btn);

        JButton ReturnBook_clear_btn = new JButton("Clear");
        ReturnBook_clear_btn.setBounds(240, 350, 150, 20);
        ReturnBook_clear_btn.setFont(COURIER_NEW_PLAIN);
        ReturnBook_clear_btn.setForeground(TAUPE);
        ReturnBook_clear_btn.setBackground(LIGHT_YELLOW);
        ReturnBook_clear_btn.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_clear_btn);

        JButton ReturnBook_home_btn = new JButton("Home");
        ReturnBook_home_btn.setBounds(200, 390, 100, 20);
        ReturnBook_home_btn.setFont(COURIER_NEW_PLAIN);
        ReturnBook_home_btn.setForeground(TAUPE);
        ReturnBook_home_btn.setBackground(LIGHT_YELLOW);
        ReturnBook_home_btn.setBorder(LINE_BORDER);
        ReturnBook_Menu.add(ReturnBook_home_btn);

        ReturnBook_Menu.setVisible(false);



        //Connecting Backend

                //addBook

        addBook_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                Main_Menu.setVisible(false);
                addBook_Menu.setVisible(true);

            }

        });

        addBook_Add_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                if(addBook_bookName_txt.getText().equals("") || addBook_serialNo_txt.getText().equals("")){

                    JOptionPane.showMessageDialog(null, "Please Fill All The Sections.");

                }else{

                    String message = system.Add_Book(addBook_bookName_txt.getText(), addBook_serialNo_txt.getText());
                    JOptionPane.showMessageDialog(null, message);
                    addBook_bookName_txt.setText("");
                    addBook_serialNo_txt.setText("");

                }

            }

        });

        addBook_home_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                addBook_Menu.setVisible(false);
                Main_Menu.setVisible(true);

            }

        });

            //SearchBook

        searchBook_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                Main_Menu.setVisible(false);
                searchBook_Menu.setVisible(true);
            }

        });

        searchBook_search_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                if(searchBook_bookName_txt.getText().equals("") || searchBook_serialNo_txt.getText().equals("")){

                    JOptionPane.showMessageDialog(null, "Please Fill All The Sections.");

                }else{

                    String message = system.Search_Book(searchBook_bookName_txt.getText(), searchBook_serialNo_txt.getText());
                    JOptionPane.showMessageDialog(null, message);
                    searchBook_bookName_txt.setText("");
                    searchBook_serialNo_txt.setText("");

                }

            }

        });

        searchBook_home_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                searchBook_Menu.setVisible(false);
                Main_Menu.setVisible(true);

            }

        });

            //IssueBook

        issueBook_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                Main_Menu.setVisible(false);
                issueBook_Menu.setVisible(true);

            }

        });

        issueBook_issue_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                if(issueBook_StudentName_txt.getText().equals("") || issueBook_StudentID_txt.getText().equals("") || issueBook_BookName_txt.getText().equals("") || issueBook_SerialNo_txt.getText().equals("") || issueBook_IssueDate_txt.getText().equals("DD-MM-YYYY") || issueBook_ReturnDate_txt.getText().equals("DD-MM-YYYY")){

                    JOptionPane.showMessageDialog(null, "Please Fill All The Sections.");

                }else{

                    String message = system.Issue_Book(issueBook_StudentName_txt.getText(), issueBook_StudentID_txt.getText(), issueBook_BookName_txt.getText(), issueBook_SerialNo_txt.getText(), issueBook_IssueDate_txt.getText(), issueBook_ReturnDate_txt.getText());
                    JOptionPane.showMessageDialog(null, message);
                    issueBook_StudentName_txt.setText("");
                    issueBook_StudentID_txt.setText("");
                    issueBook_BookName_txt.setText("");
                    issueBook_SerialNo_txt.setText("");
                    issueBook_IssueDate_txt.setText("DD-MM-YYYY");
                    issueBook_ReturnDate_txt.setText("DD-MM-YYYY");

                }

            }

        });

        issueBook_clear_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                issueBook_StudentName_txt.setText("");
                issueBook_StudentID_txt.setText("");
                issueBook_BookName_txt.setText("");
                issueBook_SerialNo_txt.setText("");
                issueBook_IssueDate_txt.setText("DD-MM-YYYY");
                issueBook_ReturnDate_txt.setText("DD-MM-YYYY");

            }

        });

        issueBook_home_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                issueBook_Menu.setVisible(false);
                Main_Menu.setVisible(true);

            }

        });

            //returnBook

        returnBook_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                Main_Menu.setVisible(false);
                ReturnBook_Menu.setVisible(true);

            }

        });

        ReturnBook_return_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                if(ReturnBook_StudentName_txt.getText().equals("") || ReturnBook_StudentID_txt.getText().equals("") || ReturnBook_BookName_txt.getText().equals("") || ReturnBook_SerialNo_txt.getText().equals("") || ReturnBook_CurrentDate_txt.getText().equals("DD-MM-YYYY")){

                    JOptionPane.showMessageDialog(null, "Please Fill All The Sections.");

                }else{

                    String message = system.Return_Book(ReturnBook_StudentName_txt.getText(), ReturnBook_StudentID_txt.getText(), ReturnBook_BookName_txt.getText(), ReturnBook_SerialNo_txt.getText(), ReturnBook_CurrentDate_txt.getText());
                    JOptionPane.showMessageDialog(null, message);
                    ReturnBook_StudentName_txt.setText("");
                    ReturnBook_StudentID_txt.setText("");
                    ReturnBook_BookName_txt.setText("");
                    ReturnBook_SerialNo_txt.setText("");
                    ReturnBook_CurrentDate_txt.setText("DD-MM-YYYY");

                }

            }

        });

        ReturnBook_clear_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                ReturnBook_StudentName_txt.setText("");
                ReturnBook_StudentID_txt.setText("");
                ReturnBook_BookName_txt.setText("");
                ReturnBook_SerialNo_txt.setText("");
                ReturnBook_CurrentDate_txt.setText("DD-MM-YYYY");

            }

        });

        ReturnBook_home_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                ReturnBook_Menu.setVisible(false);
                Main_Menu.setVisible(true);

            }

        });

            //DisplayTable

        displayData_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                JFrame Records_Menu = new JFrame("Records");
                Records_Menu.setSize(500, 500);
                Records_Menu.getContentPane().setBackground(LIGHT_TEAL);
                Records_Menu.setDefaultCloseOperation(Main_Menu.EXIT_ON_CLOSE);
                Records_Menu.setLocationRelativeTo(null);

                String[][] records = system.Return_Records();
                String[] header = {"Student Name", "Student ID", "Book Name", "Book Serial No", "Issued Date", "Return Date"};


                JTable Records_Table = new JTable(records, header);
                Records_Table.setForeground(RED);
                Records_Table.setBackground(LIGHT_YELLOW);
                Records_Table.setDefaultEditor(Object.class, null);

                JScrollPane scroll_Table = new JScrollPane(Records_Table);

                Records_Menu.setLayout(new BorderLayout());
                Records_Menu.add(scroll_Table, BorderLayout.NORTH);

                JButton Records_Home_btn = new JButton("Home");
                Records_Home_btn.setSize(200, 20);
                Records_Home_btn.setFont(COURIER_NEW_PLAIN);
                Records_Home_btn.setForeground(TAUPE);
                Records_Home_btn.setBackground(LIGHT_YELLOW);
                Records_Home_btn.setBorder(LINE_BORDER);


                Records_Menu.add(Records_Home_btn, BorderLayout.SOUTH);

                Main_Menu.setVisible(false);
                Records_Menu.setVisible(true);

                    //connecting the home button

                Records_Home_btn.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(ActionEvent e){

                        Main_Menu.setVisible(true);
                        Records_Menu.setVisible(false);

                    }

                });

            }

        });

        exit_btn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                System.exit(0);

            }

        });

    }

}
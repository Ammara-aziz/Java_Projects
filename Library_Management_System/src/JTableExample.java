import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
public class JTableExample {
    JFrame frame;
    JTable table;
    JTableExample() {
        frame = new JFrame("JTable Example");
        String[][] data = {
                {"Kundan Kumar Jha", "4031", "CSE"},
                {"Anand Jha", "6014", "IT"}
        };
        String[] columnNames = {"Name", "Roll Number", "Department"};
        table = new JTable(data, columnNames);
        table.setBounds(30, 40, 200, 300);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);
        frame.setSize(500, 200);
        frame.setVisible(true);
    }
    public static void main(String[] args) {
        new JTableExample();
    }
}
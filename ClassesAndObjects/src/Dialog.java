// Sample code to illustrate a simple backend and GUI connection
import javax.swing.*;

public class Dialog {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple GUI");
        JButton button = new JButton("Fetch Data");
        button.addActionListener(e -> {
            String data = Backend.getData(); // Call to backend
            JOptionPane.showMessageDialog(frame, data);
        });
        frame.add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class Backend {
    public static String getData() {
        return "Hello from the backend!";
    }
}
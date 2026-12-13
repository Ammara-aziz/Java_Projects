import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame{
    public static void main(String[] args){
        JFrame fram = new JFrame("Calculator");
        fram.setSize(400, 600);
        ButtonGroup group = new ButtonGroup();
        JPanel pl = new JPanel();

        JLabel num1 = new JLabel("First Number");
        JLabel num2 = new JLabel("Second Number");
        JTextField numtext1 = new JTextField(16);
        JTextField numtext2 = new JTextField(16);

        /*JRadioButton add = new JRadioButton("+");
        JRadioButton subtract = new JRadioButton("-");
        JRadioButton multiply = new JRadioButton("*");
        JRadioButton divide = new JRadioButton("/");*/

        JCheckBox sum = new JCheckBox("+");
        JCheckBox subtract = new JCheckBox("-");
        JCheckBox multiply = new JCheckBox("*");
        JCheckBox divide = new JCheckBox("/");

        JButton calculatebtn = new JButton("Calculate");

        calculatebtn.addActionListener(e -> {
            double result = 0;
            int a = Integer.parseInt(numtext1.getText());
            int b = Integer.parseInt(numtext2.getText());
            if (divide.isSelected()){
                result  = a/b;
                JOptionPane.showMessageDialog(result,"Division ");
            }
            else if (multiply.isSelected()){
                result  = a*b;
                JOptionPane.showMessageDialog(result,"multiplication ");
            }
            else if(sum.isSelected()){
                result  = a+b;
                JOptionPane.showMessageDialog(result,"sum ");
            } else if (subtract.isSelected()) {
                result  = a-b;
                JOptionPane.showMessageDialog(result,"subtraction ");
            }

        });
        JButton clearbtn = new JButton("Clear All");

        clearbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numtext2.setText(" ");
                numtext1.setText("");
                divide.setText(null);
                multiply.setText(null);
                sum.setText(null);
                subtract.setText(null);
                group.clearSelection();
            }
        } );


        JLabel answerlabel = new JLabel("Answer Here");
        JLabel l = new JLabel("Result");

        pl.add(num1);
        pl.add(numtext1);
        pl.add(num2);
        pl.add(numtext2);

        pl.add(multiply);
        pl.add(divide);
        pl.add(sum);
        pl.add(subtract);


        group.add(divide);
        group.add(multiply);
        group.add(sum);
        group.add(subtract);
        pl.add(calculatebtn);
        pl.add(clearbtn);
        pl.add(answerlabel);
        pl.add(l);



        fram.add(pl);
        fram.setVisible(true);
        fram.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


}


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4;

    Calculator() {
        setTitle("Simple Calculator");
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("First Number:"));
        t1 = new JTextField();
        add(t1);

        add(new JLabel("Second Number:"));
        t2 = new JTextField();
        add(t2);

        add(new JLabel("Result:"));
        t3 = new JTextField();
        t3.setEditable(false);
        add(t3);

        b1 = new JButton("+");
        b2 = new JButton("-");
        b3 = new JButton("*");
        b4 = new JButton("/");

        add(b1);
        add(b2);
        add(b3);
        add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == b1)
                result = a + b;
            else if (e.getSource() == b2)
                result = a - b;
            else if (e.getSource() == b3)
                result = a * b;
            else if (e.getSource() == b4) {
                if (b == 0) {
                    JOptionPane.showMessageDialog(this,
                        "Cannot divide by zero!");
                    return;
                }
                result = a / b;
            }

            t3.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
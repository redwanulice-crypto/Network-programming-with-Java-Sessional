
import javax.swing.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args) {
        JFrame f = new JFrame("Simple Calculator");

        JTextField t1 = new JTextField();
        t1.setBounds(30, 30, 100, 30);

        JTextField t2 = new JTextField();
        t2.setBounds(150, 30, 100, 30);

        JLabel result = new JLabel("Result: ");
        result.setBounds(30, 130, 200, 30);

        JButton add = new JButton("+");
        add.setBounds(30, 80, 50, 30);

        JButton sub = new JButton("-");
        sub.setBounds(90, 80, 50, 30);

        JButton mul = new JButton("*");
        mul.setBounds(150, 80, 50, 30);

        JButton div = new JButton("/");
        div.setBounds(210, 80, 50, 30);

        add.addActionListener(e -> {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            result.setText("Result: " + (a + b));
        });

        sub.addActionListener(e -> {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            result.setText("Result: " + (a - b));
        });

        mul.addActionListener(e -> {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            result.setText("Result: " + (a * b));
        });

        div.addActionListener(e -> {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());

            if (b != 0)
                result.setText("Result: " + (a / b));
            else
                result.setText("Cannot divide by zero");
        });

        f.add(t1);
        f.add(t2);
        f.add(add);
        f.add(sub);
        f.add(mul);
        f.add(div);
        f.add(result);

        f.setSize(310, 220);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

import javax.swing.*;

public class StudentForm {
    public static void main(String[] args) {
        JFrame f = new JFrame("Student Form");

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(30, 30, 100, 30);

        JTextField t1 = new JTextField();
        t1.setBounds(130, 30, 150, 30);

        JLabel l2 = new JLabel("Roll:");
        l2.setBounds(30, 80, 100, 30);

        JTextField t2 = new JTextField();
        t2.setBounds(130, 80, 150, 30);

        JButton b = new JButton("Submit");
        b.setBounds(100, 140, 100, 30);

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(b);

        f.setSize(350, 250);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

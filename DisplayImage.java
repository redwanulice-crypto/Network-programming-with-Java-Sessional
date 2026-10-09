
import javax.swing.*;

public class DisplayImage {
    public static void main(String[] args) {
        JFrame f = new JFrame("Display Image");

        ImageIcon img = new ImageIcon("image.jpg");
        JLabel l = new JLabel(img);

        f.add(l);
        f.setSize(1365, 2048);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
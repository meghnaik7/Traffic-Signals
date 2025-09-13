import java.awt.*;
import javax.swing.*;

public class FlowCenter {
    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout CENTER");
        frame.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 15));

        frame.add(new JButton("Left"));
        frame.add(new JButton("Center"));
        frame.add(new JButton("Right"));

        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

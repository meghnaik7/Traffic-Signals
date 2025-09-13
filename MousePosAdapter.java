import java.awt.*;
import java.awt.event.*;

public class MousePosAdapter extends Frame {
    int x, y;

    MousePosAdapter() {
        setSize(300, 300);
        setVisible(true);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Add mouse listener using MouseAdapter
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                repaint();
            }
        });
    }

    public void paint(Graphics g) {
        g.drawString("Mouse Pressed at (" + x + "," + y + ")", 100, 100);
    }

    public static void main(String[] args) {
        new MousePosAdapter();
    }
}

import java.awt.*;

public class ColoredCircleDemo extends Frame {

    ColoredCircleDemo() {
        setTitle("Circle Demo (Red Fill + Blue Border)");
        setSize(300, 300);
        setVisible(true);
    }

    // Override paint method
    public void paint(Graphics g) {
        // Fill circle with red
        g.setColor(Color.RED);
        g.fillOval(100, 100, 100, 100);   // x, y, width, height

        // Draw circumference in blue
        g.setColor(Color.BLUE);
        g.drawOval(100, 100, 100, 100);   // same position & size
    }

    public static void main(String[] args) {
        new ColoredCircleDemo();
    }
}

import java.awt.*;

public class PanelDemo {
    public static void main(String[] args) {
        Frame f = new Frame("Container demo");

        // Create components
        TextField t1 = new TextField(20);
        TextField t2 = new TextField(20);
        Button b = new Button("Click");

        // Create a Panel and add components into it
        Panel p = new Panel();
        p.add(t1);
        p.add(t2);
        p.add(b);

        // Add Panel to Frame
        f.add(p);

        // Frame settings
        f.setSize(400, 400);
        f.setVisible(true);
    }
}

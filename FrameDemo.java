import java.awt.*;

public class FrameDemo {
    public static void main(String[] args) {
        Frame f = new Frame("Container demo");

        // Create components
        TextField t1 = new TextField(20);
        TextField t2 = new TextField(20);
        Button b = new Button("Click");

        // Set layout and add components directly to Frame
        f.setLayout(new FlowLayout());
        f.add(t1);
        f.add(t2);
        f.add(b);

        // Frame settings
        f.setSize(400, 400);
        f.setVisible(true);
    }
}

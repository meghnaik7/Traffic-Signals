import java.awt.*;
import java.awt.event.*;

public class TrafficLightAWT extends Frame implements ItemListener {
    Checkbox redBtn, yellowBtn, greenBtn;
    CheckboxGroup group;

    public TrafficLightAWT() {
        setTitle("Traffic Light Simulation");
        setSize(300, 500);
        setLayout(new FlowLayout());

        // Create CheckboxGroup (radio button style)
        group = new CheckboxGroup();

        // Create checkboxes inside the group
        redBtn = new Checkbox("Red", group, false);
        yellowBtn = new Checkbox("Yellow", group, false);
        greenBtn = new Checkbox("Green", group, false);

        // Add listeners
        redBtn.addItemListener(this);
        yellowBtn.addItemListener(this);
        greenBtn.addItemListener(this);

        // Add checkboxes to frame
        add(redBtn);
        add(yellowBtn);
        add(greenBtn);

        // Handle window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        repaint(); // redraw whenever selection changes
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        g.drawRect(100, 100, 100, 300);

        g.setColor(Color.GRAY);
        g.fillOval(120, 120, 60, 60); // red
        g.fillOval(120, 200, 60, 60); // yellow
        g.fillOval(120, 280, 60, 60); // green

        // Get currently selected checkbox
        Checkbox selected = group.getSelectedCheckbox();

        if (selected == redBtn) {
            g.setColor(Color.RED);
            g.fillOval(120, 120, 60, 60);
        } else if (selected == yellowBtn) {
            g.setColor(Color.YELLOW);
            g.fillOval(120, 200, 60, 60);
        } else if (selected == greenBtn) {
            g.setColor(Color.GREEN);
            g.fillOval(120, 280, 60, 60);
        }
    }

    public static void main(String[] args) {
        new TrafficLightAWT();
    }
}

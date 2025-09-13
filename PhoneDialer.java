import java.awt.*;

public class PhoneDialer extends Frame {
    TextField display;
    TextField display2;
    Button b[];

    PhoneDialer() {
        // Use BorderLayout for main frame
        setLayout(new BorderLayout());

        // TextField at the top
        display = new TextField();
        add(display, BorderLayout.NORTH);

        // Panel for buttons
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridLayout(4, 3));

        // Button labels
        String labels[] = {
            "1", "2", "3",
            "4", "5", "6",
            "7", "8", "9",
            "*", "0", "#"
        };

        // Create and add buttons
        b = new Button[labels.length];
        for (int i = 0; i < labels.length; i++) {
            b[i] = new Button(labels[i]);
            buttonPanel.add(b[i]);
        }

        // Add panel to center
        add(buttonPanel, BorderLayout.CENTER);

        display2 = new TextField();
        add(display2,BorderLayout.EAST);

        // Frame settings
        setTitle("Phone Dialer");
        setSize(300, 400);
        setVisible(true);

        // Close button functionality
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        new PhoneDialer();
    }
}

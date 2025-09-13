import java.awt.*;
import java.awt.event.*;

public class CapitalTextDemo extends Frame implements ActionListener {
    TextField inputField, outputField;

    // Constructor
    CapitalTextDemo() {
        // Set layout
         setLayout(new GridLayout(2, 1, 10, 10)); 

        // Create text fields
        inputField = new TextField(30);
        outputField = new TextField(30);
        outputField.setEditable(false); // Output field only display

        // Add components
        add(inputField);
        add(outputField);

        // Register ActionListener for inputField
        inputField.addActionListener(this);

        // Frame settings
        setTitle("Capital Text Demo");
        setSize(400, 120);
        setVisible(true);

        // Close window event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // Handle event
    public void actionPerformed(ActionEvent e) {
        String text = inputField.getText();        // Get user input
        outputField.setText(text.toUpperCase());  // Convert to uppercase
    }

    public static void main(String[] args) {
        new CapitalTextDemo();
    }
}

import java.awt.*;
import java.awt.event.*;

class First extends Frame implements KeyListener {
    String text = "";  
    Label label;

    First() {
        super("KeyEvent Input Example");
        setSize(500, 300);
        setLayout(new FlowLayout());

        label = new Label("Type here: ");
        add(label);
        addKeyListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }
    public void keyTyped(KeyEvent e) {
        char ch = e.getKeyChar();

        if (ch == '\n') {  
            label.setText("You typed: " + text);
            text = "";
        } else {
            text += ch; 
            label.setText("Typing: " + text);
        }
    }
    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        new First();
    }
}
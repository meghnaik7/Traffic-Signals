import java.awt.*;
import java.awt.event.*;

public class CardLayoutAWT extends Frame implements ActionListener {
    CardLayout cardLayout;
    Panel cardPanel;

    public CardLayoutAWT() {
        
        setTitle("CardLayout in AWT");
        setSize(400, 300);
        setLayout(new BorderLayout());

        // Create CardLayout and Panel
        cardLayout = new CardLayout();
        cardPanel = new Panel(cardLayout);

        // Create card panels
        Panel card1 = new Panel();
        card1.setBackground(Color.CYAN);
        card1.add(new Label("This is Card 1"));

        Panel card2 = new Panel();
        card2.setBackground(Color.PINK);
        card2.add(new Label("This is Card 2"));

        Panel card3 = new Panel();
        card3.setBackground(Color.LIGHT_GRAY);
        card3.add(new Label("This is Card 3"));

        // Add cards with names
        cardPanel.add("Card1", card1);
        cardPanel.add("Card2", card2);
        cardPanel.add("Card3", card3);

        // Buttons for navigation
        Panel buttonPanel = new Panel();
        Button next = new Button("Next");
        Button prev = new Button("Previous");
        Button show2 = new Button("Show Card 2");

        next.addActionListener(this);
        prev.addActionListener(this);
        show2.addActionListener(this);

        buttonPanel.add(prev);
        buttonPanel.add(next);
        buttonPanel.add(show2);

        // Add to frame
        add(cardPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);

        // Close window on X click
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // Handle button clicks
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.equals("Next")) {
            cardLayout.next(cardPanel);
        } else if (cmd.equals("Previous")) {
            cardLayout.previous(cardPanel);
        } else if (cmd.equals("Show Card 2")) {
            cardLayout.show(cardPanel, "Card2");
        }
    }

    public static void main(String[] args) {
        new CardLayoutAWT();
    }
}

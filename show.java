import java.awt.*;
import java.awt.event.*;



public class show extends Frame implements ActionListener
{
    TextField t1,t2,t3;
    Button a,s,m,d,clear;

    public show()
    {
        setLayout(new GridLayout(4, 2, 10, 10));

        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);

        a = new Button("+");
        s = new Button("-");
        m = new Button("*");
        d = new Button("/");
        clear = new Button("Clear");

        add(new Label("First:"));
        add(t1);
        add(new Label("Second:"));
        add(t2);
        add(new Label("Result:"));
        add(t3);
        add(a);
        add(s);
        add(m);
        add(d);
        add(clear);

        a.addActionListener(this);
        s.addActionListener(this);
        m.addActionListener(this);
        d.addActionListener(this);
        clear.addActionListener(this);

        setSize(300,200);
        setTitle("AWt cal");
        setVisible(true);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
    }

        public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == a) {
                result = num1 + num2;
            } else if (e.getSource() == s) {
                result = num1 - num2;
            } else if (e.getSource() == m) {
                result = num1 * num2;
            } else if (e.getSource() == d) {
                if (num2 != 0)
                    result = num1 / num2;
                else
                    t3.setText("Error: Divide by 0");
                return;
            } else if (e.getSource() == clear) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            t3.setText(String.valueOf(result));
        } catch (Exception ex) {
            t3.setText("Invalid Input");
        }
    }

    public static void main(String args[])
    {
        new show();
    }

}



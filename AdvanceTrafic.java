import java.awt.*;
import java.awt.event.*;


public class AdvanceTrafic extends Frame implements ActionListener{

    String select = "";
    public AdvanceTrafic()
    {
        setTitle("Trafic lights");
        setSize(400,300);
        setLayout(new FlowLayout());
        setVisible(true);
        

        MenuBar mb = new MenuBar();
        Menu m = new Menu("select");

        MenuItem m1 = new MenuItem("Red");
        MenuItem m2 = new MenuItem("Yellow");
        MenuItem m3 = new MenuItem("Green"); 

        
        m.add(m1);
        m.add(m2);
        m.add(m3);

        mb.add(m);

        setMenuBar(mb);

        m1.addActionListener(this);
        m2.addActionListener(this);
        m3.addActionListener(this);

        
    }

    public void actionPerformed(ActionEvent e) {
        select = e.getActionCommand();
        repaint();
    }

    public void paint(Graphics g)
    {
         g.setColor(Color.BLACK);
        g.fillRect(150, 80, 100, 220);

        g.setColor(select.equals("Red")? Color.RED: Color.GRAY);
        g.fillOval(175, 100, 50, 50);
        g.setColor(select.equals("Yellow")? Color.YELLOW: Color.GRAY);
        g.fillOval(175, 160, 50, 50);
        g.setColor(select.equals("Green")? Color.GREEN: Color.GRAY);
        g.fillOval(175, 220, 50, 50);
    }

    public static void main(String[] args) {
        new AdvanceTrafic();
    }



}
    

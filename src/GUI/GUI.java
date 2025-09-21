package GUI;

import javax.swing.*;
import java.awt.*;

public class GUI extends JFrame {

    private final int wysokosc = 700;
    private final int szerokosc = 1200;

    public GUI()
    {
        init();
    }

    private void init()
    {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Uczelnia");
        setSize(szerokosc,wysokosc);
        setResizable(false);
        setLayout(new BorderLayout());
        createAndShowGUI();
    }

    private static class Tlo extends JPanel
    {
        public void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Image obrazek = new ImageIcon("gwiazdki.png").getImage();
            g.drawImage(obrazek, 0, 0, this);

        }
    }

    private void createAndShowGUI()
    {
        Tlo tlo = new Tlo();
        tlo.setLayout(new BorderLayout());
        tlo.setPreferredSize(new Dimension(getWidth(),getHeight()));

        Panel_Wyszukiwanie panelWyszukiwanie = new Panel_Wyszukiwanie(this.getWidth()/5,this.getHeight());
        tlo.add(panelWyszukiwanie,BorderLayout.WEST);
        Panel_Danych panelDanych = new Panel_Danych(this.getWidth()*3/5,this.getHeight());
        tlo.add(panelDanych,BorderLayout.CENTER);
        Panel_Zapis panelZapis = new Panel_Zapis(this.getWidth()/5,this.getHeight());
        tlo.add(panelZapis,BorderLayout.EAST);

        this.getContentPane().add(tlo);
        pack();
        setVisible(true);
    }

}

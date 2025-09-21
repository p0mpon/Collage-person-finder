package GUI;

import Main.Dane;
import funkcje.Funkcje_Usuwania;
import osoby.Osoba;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static GUI.Panel_Danych.createButton;
import static GUI.Panel_Danych.lista;
import static Serializacja.Serializacja.zapiszKursy;
import static Serializacja.Serializacja.zapiszOsoby;
import static funkcje.Funkcje_Usuwania.usunDuplikaty;
import static funkcje.Funkcje_Wyszukiwania.wyszukajDuplikaty;

public class Panel_Zapis extends JPanel {

    private final int szerokosc = 220;
    private final int wysokosc = 260;

    public Panel_Zapis(int width, int height)
    {
        setPreferredSize(new Dimension(width, height));
        setOpaque(false);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds((width-szerokosc)/2,(height-wysokosc)/2,szerokosc,wysokosc);
        panel.setBackground(Color.decode("#9bb3eb"));
        panel.setBorder(new LineBorder(Color.decode("#683a87"),2,true));
        add(panel);

        JButton usuwanieDuplikatow = createButton("Usuń duplikaty");
        usuwanieDuplikatow.setBounds(20,40,180,60);
        usuwanieDuplikatow.setFont(new Font("Monospaced",Font.BOLD,18));
        usuwanieDuplikatow.addActionListener(new usuwanieDuplikatow());
        panel.add(usuwanieDuplikatow);

        JButton zapis = createButton("Zapisz dane");
        zapis.setBounds(20,160,180,60);
        zapis.setFont(new Font("Monospaced",Font.BOLD,18));
        zapis.addActionListener(new Zapis());
        panel.add(zapis);

    }

    private class Zapis implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            zapiszOsoby(Dane.getInstance().getOsoby());
            zapiszKursy(Dane.getInstance().getKursy());
            JOptionPane.showMessageDialog(null, "Zapisano zmiany");
        }

    }

    private class usuwanieDuplikatow implements ActionListener{

        private ArrayList<Osoba> bezDuplikatow;
        private ArrayList<Osoba> duplikaty;

        @Override
        public void actionPerformed(ActionEvent e) {
            bezDuplikatow = usunDuplikaty(Dane.getInstance().getOsoby());
            duplikaty = wyszukajDuplikaty(Dane.getInstance().getOsoby(), bezDuplikatow);
            if(duplikaty.isEmpty()){
                JOptionPane.showMessageDialog(null, "Nie znaleziono duplikatów");
            }
            else {
                new dialogDuplikaty();
            }
        }

        private class dialogDuplikaty extends JDialog{

            public dialogDuplikaty()
            {
                setTitle("Duplikaty");
                setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                setLocationRelativeTo(null);
                setResizable(false);
                setAlwaysOnTop(true);
                setSize(900,300);

                JPanel panel = new JPanel();
                panel.setLayout(new BorderLayout());

                DefaultListModel<Osoba> duplikatyLista = new DefaultListModel<>();
                duplikatyLista.addAll(duplikaty);
                JScrollPane scrollPane = lista(duplikatyLista);
                scrollPane.setPreferredSize(new Dimension(900,210));
                panel.add(scrollPane,BorderLayout.NORTH);

                JButton zatwierdzenie = createButton("Usuń te duplikaty");
                zatwierdzenie.setFont(new Font("Comic Sans MS",Font.PLAIN,22));
                zatwierdzenie.setPreferredSize(new Dimension(900,55));
                zatwierdzenie.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Dane.getInstance().setOsoby(Funkcje_Usuwania.usunDuplikaty(Dane.getInstance().getOsoby()));
                        Dane.getInstance().powiadomObserwatorow();
                        dialogDuplikaty.this.dispose();
                    }
                });
                panel.add(zatwierdzenie,BorderLayout.SOUTH);

                add(panel);

                setVisible(true);
            }

        }
    }

}

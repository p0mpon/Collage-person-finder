package GUI;

import Main.Dane;
import funkcje.Funkcje_Wyszukiwania;
import kursy.Kurs;
import osoby.Osoba;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static GUI.Dialog_Usun.*;
import static GUI.Panel_Danych.createButton;
import static GUI.Panel_Danych.lista;

public class Panel_Wyszukiwanie extends JPanel {

    private final int szerokosc = 220;
    private final int wysokosc = 360;

    public Panel_Wyszukiwanie(int width, int height)
    {
        setPreferredSize(new Dimension(width,height));
        setOpaque(false);
        setLayout(null);

        JPanel wyszukiwanie = new JPanel();
        wyszukiwanie.setLayout(null);
        wyszukiwanie.setBounds((width-szerokosc)/2,(height-wysokosc)/2,szerokosc,wysokosc);
        wyszukiwanie.setBackground(Color.decode("#9bb3eb"));
        wyszukiwanie.setBorder(new LineBorder(Color.decode("#683a87"),2,true));

        JLabel label = new JLabel("Wyszukaj:");
        labelLook(label);
        label.setFont(new Font("Monospaced",Font.BOLD,20));
        label.setBounds(60,15,120,30);
        wyszukiwanie.add(label);

        String [] opcje = {"Pracownika","Studenta","Kurs"};
        JComboBox<String> typ = new JComboBox<>(opcje);
        comboBoxLook(typ);
        typ.setBounds(30,20+30,160,40);
        typ.setFont(new Font("Monospaced",Font.BOLD,18));
        wyszukiwanie.add(typ);

        JLabel label2 = new JLabel("Na podstawie:");
        labelLook(label2);
        label2.setFont(new Font("Monospaced",Font.BOLD,20));
        label2.setBounds(35,5+100,180,30);
        wyszukiwanie.add(label2);

        //krysteria studenta
        String [] kryteriaStudent = {"Imienia","Nazwiska","Numeru indeksu","Roku studiów"};
        JComboBox<String> kryteriumStudent = new JComboBox<>(kryteriaStudent);
        comboBoxLook(kryteriumStudent);
        kryteriumStudent.setBounds(30,10+130,160,40);
        kryteriumStudent.setFont(new Font("Monospaced",Font.BOLD,18));
        //kryteria pracownika
        String [] kryteriaPracownik = {"Imienia","Nazwiska","Stażu pracy","Stanowiska","Pensji","Nadgodzin"};
        JComboBox<String> kryteriumPracownik = new JComboBox<>(kryteriaPracownik);
        comboBoxLook(kryteriumPracownik);
        kryteriumPracownik.setBounds(30,10+130,160,40);
        kryteriumPracownik.setFont(new Font("Monospaced",Font.BOLD,18));
        wyszukiwanie.add(kryteriumPracownik);
        //kryteria kursow
        String [] kryteriaKurs = {"Nazwy","Typu zajęć","Nazwiska i imienia prowadzącego","Punktów ECTS"};
        JComboBox<String> kryteriumKurs = new JComboBox<>(kryteriaKurs);
        comboBoxLook(kryteriumKurs);
        kryteriumKurs.setBounds(30,10+130,160,40);
        kryteriumKurs.setFont(new Font("Monospaced",Font.BOLD,18));

        typ.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(typ.getSelectedItem().equals("Pracownika"))
                {
                    wyszukiwanie.remove(kryteriumStudent);
                    wyszukiwanie.remove(kryteriumKurs);
                    wyszukiwanie.add(kryteriumPracownik);
                }
                else if(typ.getSelectedItem().equals("Studenta"))
                {
                    wyszukiwanie.remove(kryteriumPracownik);
                    wyszukiwanie.remove(kryteriumKurs);
                    wyszukiwanie.add(kryteriumStudent);
                }
                else if(typ.getSelectedItem().equals("Kurs"))
                {
                    wyszukiwanie.remove(kryteriumStudent);
                    wyszukiwanie.remove(kryteriumPracownik);
                    wyszukiwanie.add(kryteriumKurs);
                }
            }
        });

        JLabel label3 = new JLabel("Klucz:");
        labelLook(label3);
        label3.setFont(new Font("Monospaced",Font.BOLD,20));
        label3.setBounds(80,195,140,30);
        wyszukiwanie.add(label3);

        JTextField klucz = new JTextField();
        textFieldLook(klucz);
        klucz.setFont(new Font("Monospaced",Font.BOLD,16));
        klucz.setBounds(30,230,160,40);
        wyszukiwanie.add(klucz);

        JButton szukaj = createButton("Szukaj");
        szukaj.setBounds(40,290,140,40);
        szukaj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!klucz.getText().isEmpty())
                {
                    boolean poprawne = true;
                    if(typ.getSelectedItem().equals("Pracownika"))
                    {
                        DefaultListModel<Osoba> listModelP = new DefaultListModel<>();
                        if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[0])) {
                            listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoImieniu(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[1])){
                            listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoNazwisku(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[2])){
                            try {
                                listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoStazuPracy(Dane.getInstance().getOsoby(), Integer.valueOf(klucz.getText())));
                            }
                            catch (NumberFormatException nfe) {
                                poprawne=false;
                                JOptionPane.showMessageDialog(null, "Staż pracy musi być liczbą");
                            }
                        }
                        else if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[3])){
                            listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoStanowisku(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[4])){
                            try {
                                listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoPensji(Dane.getInstance().getOsoby(),Integer.valueOf(klucz.getText())));
                            }
                            catch (NumberFormatException nfe) {
                                poprawne=false;
                                JOptionPane.showMessageDialog(null, "Pensja musi być liczbą");
                            }
                        }
                        else if(kryteriumPracownik.getSelectedItem().equals(kryteriaPracownik[5])){
                            try{
                                listModelP.addAll(Funkcje_Wyszukiwania.wyszukajPracownikaPoNadgodzinach(Dane.getInstance().getOsoby(),Integer.valueOf(klucz.getText())));
                            }
                            catch (NumberFormatException nfe) {
                                poprawne=false;
                                JOptionPane.showMessageDialog(null, "Nadgodziny muszą być liczbą");
                            }
                        }

                        if(poprawne) {
                            if (listModelP.isEmpty())
                                JOptionPane.showMessageDialog(null, "Nie znaleziono żadnych pracowników");
                            else
                                new Wyszukane(listModelP);
                        }
                    }
                    else if(typ.getSelectedItem().equals("Studenta"))
                    {
                        DefaultListModel<Osoba> listModelS = new DefaultListModel<>();
                        if(kryteriumStudent.getSelectedItem().equals(kryteriaStudent[0])) {
                            listModelS.addAll(Funkcje_Wyszukiwania.wyszukajStudentaPoImieniu(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumStudent.getSelectedItem().equals(kryteriaStudent[1])){
                            listModelS.addAll(Funkcje_Wyszukiwania.wyszukajStudentaPoNazwisku(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumStudent.getSelectedItem().equals(kryteriaStudent[2])){
                            listModelS.addAll(Funkcje_Wyszukiwania.wyszukajStudentaPoIndeksie(Dane.getInstance().getOsoby(),klucz.getText()));
                        }
                        else if(kryteriumStudent.getSelectedItem().equals(kryteriaStudent[3])){
                            try{
                                listModelS.addAll(Funkcje_Wyszukiwania.wyszukajStudentaPoRokuStudiow(Dane.getInstance().getOsoby(),Integer.valueOf(klucz.getText())));
                            }
                            catch (NumberFormatException nfe) {
                                poprawne=false;
                                JOptionPane.showMessageDialog(null, "Rok studiów musi być liczbą");
                            }
                        }

                        if(poprawne) {
                            if (listModelS.isEmpty())
                                JOptionPane.showMessageDialog(null, "Nie znaleziono żadnych studentów");
                            else
                                new Wyszukane(listModelS);
                        }
                    }
                    else if(typ.getSelectedItem().equals("Kurs"))
                    {
                        DefaultListModel<Kurs> listModelK = new DefaultListModel<>();
                        if(kryteriumKurs.getSelectedItem().equals(kryteriaKurs[0])) {
                            listModelK.addAll(Funkcje_Wyszukiwania.wyszukajKursPoNazwie(Dane.getInstance().getKursy(),klucz.getText()));
                        }
                        else if(kryteriumKurs.getSelectedItem().equals(kryteriaKurs[1])){
                            listModelK.addAll(Funkcje_Wyszukiwania.wyszukajKursPoTypie(Dane.getInstance().getKursy(),klucz.getText()));
                        }
                        else if(kryteriumKurs.getSelectedItem().equals(kryteriaKurs[2])){
                            listModelK.addAll(Funkcje_Wyszukiwania.wyszukajKursPoProwadzacym(Dane.getInstance().getKursy(),klucz.getText()));
                        }
                        else if(kryteriumKurs.getSelectedItem().equals(kryteriaKurs[3])){
                            try{
                                poprawne=false;
                                listModelK.addAll(Funkcje_Wyszukiwania.wyszukajKursPoPunktachECTS(Dane.getInstance().getKursy(),Integer.valueOf(klucz.getText())));
                            }
                            catch (NumberFormatException nfe) {
                                JOptionPane.showMessageDialog(null, "Punkty ECTS muszą być liczbą");
                            }
                        }
                        if(poprawne) {
                            if (listModelK.isEmpty())
                                JOptionPane.showMessageDialog(null, "Nie znaleziono żadnych kursów");
                            else
                                new Wyszukane(listModelK);
                        }
                    }
                }
                else
                    JOptionPane.showMessageDialog(null, "Należy wypełnić pole klucza");
            }
        });
        wyszukiwanie.add(szukaj);

        add(wyszukiwanie,BorderLayout.CENTER);
    }

    private class Wyszukane extends JDialog{

        private final int height = 200;
        private final int width = 800;

        public <T> Wyszukane(DefaultListModel<T> defaultListModel)
        {
            setTitle("Wyniki");
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
            setResizable(false);
            setAlwaysOnTop(true);
            setSize(width,height);
            JPanel panel = new JPanel();
            panel.setBackground(Color.decode("#ffe4fa"));
            panel.setLayout(null);

            JScrollPane scrollPane = lista(defaultListModel);
            scrollPane.setBounds(0,0,width,height);
            panel.add(scrollPane);

            add(panel);
            setVisible(true);
        }

    }

}

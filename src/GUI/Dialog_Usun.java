package GUI;

import Main.Dane;
import funkcje.Funkcje_Usuwania;
import kursy.Kurs;
import osoby.Osoba;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dialog_Usun extends JDialog {

    private int typ;
    private int height = 300;

    public <T> Dialog_Usun(int typ)
    {
        this.typ=typ;

        if(typ==13)
            setTitle("Usuń studenta");
        else if(typ==9)
            setTitle("Usuń pracownika");
        else if(typ==5)
            setTitle("Usuń kurs");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setAlwaysOnTop(true);
        setSize(400,height);

        add(new Panel_Usuwania());

        setVisible(true);
    }

    private class Panel_Usuwania extends JPanel{

        public <T> Panel_Usuwania()
        {
            setLayout(null);
            setBackground(Color.decode("#ffe4fa"));

            JLabel l1 = new JLabel("Po danym:");
            l1.setBounds(60,35,120,60);
            labelLook(l1);
            add(l1);

            String [] opcjePracownik = {"Imieniu","Nazwisku","Stażu pracy","Stanowisku"};
            JComboBox<String> cbP = new JComboBox<>(opcjePracownik);
            cbP.setBounds(180,50,150,30);
            comboBoxLook(cbP);

            String [] opcjeStudent = {"Imieniu","Nazwisku","Numerze indeksu","Roku studiów"};
            JComboBox<String> cbS = new JComboBox<>(opcjeStudent);
            cbS.setBounds(180,50,150,30);
            comboBoxLook(cbS);

            String [] opcjeKurs = {"Nazwie","Nazwisku i imieniu prowadzącego","Punktach ECTS"};
            JComboBox<String> cbK = new JComboBox<>(opcjeKurs);
            cbK.setBounds(180,50,150,30);
            comboBoxLook(cbK);

            JLabel l2 = new JLabel("Klucz");
            l2.setBounds(60,120,120,30);
            labelLook(l2);
            add(l2);
            JTextField tf2 = new JTextField();
            tf2.setBounds(180,120,150,30);
            textFieldLook(tf2);
            add(tf2);
            String [] stanowiska = {"Asystent","Adiunkt","Profesor nadzwyczajny","Profesor zwyczajny","Wykładowca","Referent","Specjalista","Starszy specjalista"};
            JComboBox<String> jcb = new JComboBox<>(stanowiska);
            jcb.setBounds(180,120,150,30);
            comboBoxLook(jcb);

            if(typ==5)
                add(cbK);
            else if(typ==13)
                add(cbS);
            else if(typ==9) {
                add(cbP);
                cbP.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(cbP.getSelectedItem().equals("Stanowisku"))
                        {
                            remove(tf2);
                            add(jcb);
                        }
                        else {
                            remove(jcb);
                            add(tf2);
                        }
                    }
                });
            }

            JButton usun = Panel_Danych.createButton("Usuń");
            usun.setBounds(150,190,100,30);
            usun.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(!tf2.getText().isEmpty() || ((String)cbP.getSelectedItem()).equals("Stanowisku"))
                    {
                        if(typ==5)
                        {
                            if(((String)cbK.getSelectedItem()).equals("Nazwie"))
                                Funkcje_Usuwania.usunKursPoNazwie(Dane.getInstance().getKursy(),tf2.getText());
                            else if(((String)cbK.getSelectedItem()).equals("Nazwisku i imieniu prowadzącego"))
                                Funkcje_Usuwania.usunKursPoProwadzacym(Dane.getInstance().getKursy(),tf2.getText());
                            else if(((String)cbK.getSelectedItem()).equals("Punktach ECTS")) {
                                try{
                                    Funkcje_Usuwania.usunKursPoPunktachECTS(Dane.getInstance().getKursy(), Integer.valueOf(tf2.getText()));
                                } catch (NumberFormatException nfe)
                                {
                                    JOptionPane.showMessageDialog(Dialog_Usun.this, "Punkty ECTS musza byc liczba");
                                }
                            }
                            Dialog_Usun.this.dispose();
                        }
                        else if(typ==9) //pracownik
                        {
                            if(((String)cbP.getSelectedItem()).equals("Imieniu"))
                                Funkcje_Usuwania.usunPracownikaPoImieniu(Dane.getInstance().getOsoby(),tf2.getText());
                            else if(((String)cbP.getSelectedItem()).equals("Nazwisku"))
                                Funkcje_Usuwania.usunPracownikaPoNazwisku(Dane.getInstance().getOsoby(),tf2.getText());
                            else if(((String)cbP.getSelectedItem()).equals("Stażu pracy")) {
                                try {
                                    Funkcje_Usuwania.usunPracownikaPoStazuPracy(Dane.getInstance().getOsoby(), Integer.valueOf(tf2.getText()));
                                }
                                catch (NumberFormatException nfe) {
                                    JOptionPane.showMessageDialog(Dialog_Usun.this, "Staż pracy musi byc liczba");
                                }
                            }
                            else if(((String)cbP.getSelectedItem()).equals("Stanowisku"))
                                Funkcje_Usuwania.usunPracownikaPoStanowisku(Dane.getInstance().getOsoby(),(String)jcb.getSelectedItem());
                            Dialog_Usun.this.dispose();
                        }
                        else if(typ==13) //student
                        {
                            if(((String)cbS.getSelectedItem()).equals("Imieniu"))
                                Funkcje_Usuwania.usunStudentaPoImieniu(Dane.getInstance().getOsoby(),tf2.getText());
                            else if(((String)cbS.getSelectedItem()).equals("Nazwisku"))
                                Funkcje_Usuwania.usunStudentaPoNazwisku(Dane.getInstance().getOsoby(),tf2.getText());
                            else if(((String)cbS.getSelectedItem()).equals("Numerze indeksu")) {
                                Funkcje_Usuwania.usunStudentaPoNrIndeksu(Dane.getInstance().getOsoby(), tf2.getText());
                            }
                            else if(((String)cbS.getSelectedItem()).equals("Roku studiów")) {
                                try{
                                    Funkcje_Usuwania.usunStudentaPoRokuStudiow(Dane.getInstance().getOsoby(), Integer.valueOf(tf2.getText()));
                                }
                                catch (NumberFormatException nfe){
                                    JOptionPane.showMessageDialog(Dialog_Usun.this, "Rok studiów musi byc liczbą");
                                }
                            }
                            Dialog_Usun.this.dispose();
                        }
                    }
                    else
                        JOptionPane.showMessageDialog(Dialog_Usun.this, "Nalezy wypelnic pole klucza");
                    Dane.getInstance().powiadomObserwatorow();
                }
            });
            add(usun);
        }

    }

    public static void textFieldLook(JTextField textField)
    {
        textField.setFont(new Font("Monospaced",Font.BOLD,14));
        textField.setForeground(Color.decode("#b8007a"));
        textField.setBackground(Color.decode("#ffe4fa"));
        textField.setBorder(new LineBorder(Color.decode("#ffc4eb"),2,false));
    }

    public static void comboBoxLook(JComboBox<String> jcb)
    {
        jcb.setForeground(Color.decode("#b8007a"));
        jcb.setBackground(Color.decode("#ffe4fa"));
        jcb.setFont(new Font("Monospaced",Font.BOLD,13));
    }

    public static void labelLook(JLabel l)
    {
        l.setFont(new Font("Monospaced",Font.BOLD,16));
        l.setForeground(Color.decode("#b8007a"));
    }

}

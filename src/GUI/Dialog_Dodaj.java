package GUI;

import Main.Dane;
import kursy.Kurs;
import osoby.*;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dialog_Dodaj extends JDialog {

    private int typ;
    private int nr;
    private int height = 600;
    private int space = height - 155;

    public <T> Dialog_Dodaj(int typ)
    {
        this.typ = typ;
        if(typ==8)
            nr=9;
        else
            nr=typ;
        setTitle("Dodaj");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setAlwaysOnTop(true);
        setSize(400,height);

        add(new Panel_Dodania());

        setVisible(true);
    }

    private class Panel_Dodania extends JPanel
    {
        public <T> Panel_Dodania()
        {
            setLayout(null);
            setBackground(Color.decode("#ffe4fa"));

            JLabel l1 = createLabel(0);
            add(l1);
            JTextField tf1 = createTextField(0);
            add(tf1);

            JLabel l2 = createLabel(1);
            add(l2);
            JTextField tf2 = createTextField(1);
            add(tf2);

            JLabel l3 = createLabel(2);
            add(l3);
            JTextField tf3 = createTextField(2);
            add(tf3);

            JLabel l4 = createLabel(3);
            add(l4);
            JTextField tf4 = createTextField(3);
            add(tf4);

            String [] opcje = {"Kobieta","Mężczyzna"};
            JComboBox<String> tf5 = createComboBox(4,opcje);
            JTextField tf6 = createTextField(5);
            JTextField tf7 = createTextField(6);
            JCheckBox c8 = createCheckBox(7);
            String [] stanowiskaB = {"Asystent","Adiunkt","Profesor nadzwyczajny","Profesor zwyczajny","Wykładowca"};
            JComboBox<String> jcb8b = createComboBox(7,stanowiskaB);
            String [] stanowiskaA = {"Referent","Specjalista","Starszy specjalista"};
            JComboBox<String> jcb8a = createComboBox(7,stanowiskaA);
            JTextField tf9 = createTextField(8);
            JCheckBox c9 = createCheckBox(8);
            JCheckBox c10 = createCheckBox(9);
            JCheckBox c11 = createCheckBox(10);
            JCheckBox c12 = createCheckBox(11);

            if(typ==5) //kurs
            {
                l1.setText("Nazwa");
                l2.setText("Typ");
                l3.setText("<html>Imie i nazwisko<br>prowadzacego</html>");
                l4.setText("punkty ects");
            }
            else //osoba
            {
                l1.setText("Imię");
                l2.setText("Nazwisko");
                l3.setText("PESEL");
                l4.setText("Wiek");

                JLabel l5 = createLabel(4);
                l5.setText("Płeć");
                add(l5);
                add(tf5);

                JLabel l6 = createLabel(5);
                add(l6);
                add(tf6);

                JLabel l7 = createLabel(6);
                add(l7);
                add(tf7);

                JLabel l8 = createLabel(7);
                add(l8);

                JLabel l9 = createLabel(8);
                add(l9);

                if(typ==13) //student
                {
                    l6.setText("Nr indeksu");
                    l7.setText("Rok studiów");
                    l8.setText("ERASMUS");
                    l9.setText("Studia I stopnia");
                    l9.setBounds(60,25+8*space/nr,180,60);

                    add(c8);
                    add(c9);

                    JLabel l10 = createLabel(9);
                    l10.setText("II Stopnia");
                    add(l10);
                    add(c10);

                    JLabel l11 = createLabel(10);
                    l11.setText("Stacjonarne");
                    add(l11);
                    add(c11);

                    JLabel l12 = createLabel(11);
                    l12.setText("Niestacjonarne");
                    l12.setBounds(60,25+11*space/nr,150,60);

                    add(l12);
                    add(c12);
                }
                else
                {
                    l6.setText("Staż pracy");
                    l7.setText("Pensja");
                    l8.setText("Stanowisko");
                    add(tf9);

                    if(typ==9) {
                        l9.setText("<html>Liczba<br>publikacji</html>");
                        add(jcb8b);
                    }
                    else {
                        l9.setText("<html>Liczba<br>nadgodzin</html>");
                        add(jcb8a);
                    }
                }
            }

            JButton dodaj = Panel_Danych.createButton("Dodaj");
            dodaj.setBounds(150,480,100,30);
            dodaj.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if(!tf1.getText().isEmpty() && !tf2.getText().isEmpty() && !tf3.getText().isEmpty() && !tf4.getText().isEmpty())
                    {
                        if(typ==5) { //kurs
                            try
                            {
                                Dane.getInstance().getKursy().add(new Kurs(tf1.getText(),tf2.getText(),tf3.getText(),Integer.valueOf(tf4.getText())));
                                Dialog_Dodaj.this.dispose();
                            }
                            catch (NumberFormatException nfe)
                            {
                                System.out.print("niepoprawne dane\n\n");
                                JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Punkty ECTS musza byc liczba");
                            }
                        }
                        else if(!tf6.getText().isEmpty() && !tf7.getText().isEmpty()){
                            if(typ==13) { //student
                                try
                                {
                                    Dane.getInstance().getOsoby().add(new Student(tf1.getText(),tf2.getText(),tf3.getText(),Integer.valueOf(tf4.getText())
                                            ,((String)tf5.getSelectedItem()).charAt(0),tf6.getText(),Integer.valueOf(tf7.getText()),c8.isSelected()
                                            ,c9.isSelected(),c10.isSelected(),c11.isSelected(),c12.isSelected()));
                                    Dialog_Dodaj.this.dispose();
                                }
                                catch (NumberFormatException nfe)
                                {
                                    System.out.print("niepoprawne dane\n\n");
                                    JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Wiek oraz rok studiów muszą byc liczbą");
                                }
                            }
                            else if(typ==9 && !tf9.getText().isEmpty()) { //badawczo dydaktyczny
                                try
                                {
                                    Dane.getInstance().getOsoby().add(new Pracownik_Badawczo_Dydaktyczny(tf1.getText(),tf2.getText(),tf3.getText(),
                                            Integer.valueOf(tf4.getText()),((String)tf5.getSelectedItem()).charAt(0),(String)jcb8b.getSelectedItem(),
                                            Integer.valueOf(tf6.getText()),Integer.valueOf(tf7.getText()),Integer.valueOf(tf9.getText())));
                                    Dialog_Dodaj.this.dispose();
                                }
                                catch (NumberFormatException nfe)
                                {
                                    System.out.print("niepoprawne dane\n\n");
                                    JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Wiek, staż pracy, pensja oraz liczba publikacji muszą byc liczbą");
                                }
                            }
                            else if(typ==8 && !tf9.getText().isEmpty())
                            {
                                try
                                {
                                    Dane.getInstance().getOsoby().add(new Pracownik_Administracyjny(tf1.getText(),tf2.getText(),tf3.getText(),
                                            Integer.valueOf(tf4.getText()),((String)tf5.getSelectedItem()).charAt(0),(String)jcb8b.getSelectedItem(),
                                            Integer.valueOf(tf6.getText()),Integer.valueOf(tf7.getText()),Integer.valueOf(tf9.getText())));
                                    Dialog_Dodaj.this.dispose();
                                }
                                catch (NumberFormatException nfe)
                                {
                                    System.out.print("niepoprawne dane\n\n");
                                    JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Wiek, staż pracy, pensja oraz liczba nadgodzin muszą byc liczbą");
                                }
                            }
                            else
                                JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Nalezy wypelnic wszystkie pola");
                        }
                        else
                            JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Nalezy wypelnic wszystkie pola");
                    }
                    else
                        JOptionPane.showMessageDialog(Dialog_Dodaj.this, "Nalezy wypelnic wszystkie pola");
                    Dane.getInstance().powiadomObserwatorow();
                }
            });
            add(dodaj);
        }

        public JTextField createTextField(int y)
        {
            JTextField textField = new JTextField();
            Dialog_Usun.textFieldLook(textField);
            textField.setBounds(180,40+y*space/nr,150,30);

            return textField;
        }

        public JLabel createLabel(int y)
        {
            JLabel label = new JLabel();
            Dialog_Usun.labelLook(label);
            label.setBounds(60,25+y*space/nr,120,60);

            return label;
        }

        public JCheckBox createCheckBox(int y)
        {
            JCheckBox cb = new JCheckBox();
            cb.setBounds(250,40+y*space/nr,50,30);
            cb.setBackground(this.getBackground());

            return cb;
        }

        public JComboBox<String> createComboBox(int y,String [] opcje)
        {
            JComboBox<String> jcb = new JComboBox<>(opcje);
            jcb.setBounds(180,40+y*space/nr,150,30);
            Dialog_Usun.comboBoxLook(jcb);

            return jcb;
        }

    }

}

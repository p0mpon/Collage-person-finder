package GUI;

import Komparatory.KomparatorKursow;
import Komparatory.KomparatorNazwisk;
import Komparatory.KomparatorNazwiskiImion;
import Komparatory.KomparatorNazwiskiWieku;
import Obserwator.Obserwator;
import kursy.Kurs;
import osoby.Osoba;
import Main.Dane;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Panel_Danych extends JPanel implements Obserwator {

    private DefaultListModel<Osoba> listModelOsoba = new DefaultListModel<>();
    private DefaultListModel<Osoba> listModelPracownik = new DefaultListModel<>();
    private DefaultListModel<Osoba> listModelStudent = new DefaultListModel<>();
    private DefaultListModel<Kurs> listModelKurs;

    Panel_Danych(int width, int height)
    {
        setSize(width,height);
        setOpaque(false);

        UIManager.put("TabbedPane.selected",Color.decode("#9bb3eb"));
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFocusable(false);
        tabs.setPreferredSize(new Dimension(this.getWidth(),this.getHeight()));
        tabs.setFont(new Font("Monospaced",Font.BOLD,16));
        tabs.setBackground(Color.decode("#ffe4fa"));
        tabs.setForeground(Color.decode("#b8007a"));

        JPanel osoby = new Panel_Osoby("wszyscy");
        JPanel pracownicy = new Panel_Osoby("pracownicy");
        JPanel studenci = new Panel_Osoby("studenci");
        JPanel kursy = new Panel_Kursy();

        tabs.add("Osoby",osoby);
        tabs.add("Pracownicy",pracownicy);
        tabs.add("Studenci",studenci);
        tabs.add("Kursy",kursy);

        this.add(tabs,BorderLayout.CENTER);

        Dane.getInstance().dodajObserwatora(this);
    }

    public void aktualizacja(ArrayList<Osoba> osoby, ArrayList<Osoba> pracownicy, ArrayList<Osoba> studenci, ArrayList<Kurs> kursy)
    {
        listModelOsoba.removeAllElements();
        listModelOsoba.addAll(osoby);
        listModelPracownik.removeAllElements();
        listModelPracownik.addAll(pracownicy);
        listModelStudent.removeAllElements();
        listModelStudent.addAll(studenci);
        listModelKurs.removeAllElements();
        listModelKurs.addAll(kursy);
    }

    public DefaultListModel<Osoba> getListModelOsoba() {
        return listModelOsoba;
    }

    public void setListModelOsoba(DefaultListModel<Osoba> listModelOsoba) {
        this.listModelOsoba = listModelOsoba;
    }

    public DefaultListModel<Kurs> getListModelKurs() {
        return listModelKurs;
    }

    public void setListModelKurs(DefaultListModel<Kurs> listModelKurs) {
        this.listModelKurs = listModelKurs;
    }

    private class Panel_Osoby extends JPanel
    {
        Panel_Osoby(String typ)
        {
            setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));

            JPanel butts1 = new JPanel();
            butts1.setLayout(new GridLayout(0,3));
            butts1.setPreferredSize(new Dimension(this.getWidth(),-300));

            JScrollPane scrollPane = new JScrollPane();
            if(typ.equals("wszyscy")) {
                listModelOsoba.addAll(new ArrayList<>(Dane.getInstance().getOsoby()));
                scrollPane = lista(listModelOsoba);
            }
            else if(typ.equals("studenci")) {
                listModelStudent.addAll(new ArrayList<>(Dane.getInstance().getStudenci()));
                scrollPane = lista(listModelStudent);
            }
            else if(typ.equals("pracownicy")) {
                listModelPracownik.addAll(new ArrayList<>(Dane.getInstance().getPracownicy()));
                scrollPane = lista(listModelPracownik);
            }
            JButton sortNaz = addComparator(createButton("Sortuj po nazwisku"),new KomparatorNazwisk(),typ);
            JButton sortNazIm = addComparator(createButton("Sortuj po nazwisku i imieniu"),new KomparatorNazwiskiImion(),typ);
            JButton sortNazWi = addComparator(createButton("Sortuj po nazwisku i wieku"),new KomparatorNazwiskiWieku(),typ);
            butts1.add(sortNaz);
            butts1.add(sortNazIm);
            butts1.add(sortNazWi);
            add(butts1);
            add(scrollPane);

            JPanel butts2 = edycja(typ);
            add(butts2);
        }

    }

    private class Panel_Kursy extends JPanel
    {
        Panel_Kursy()
        {
            setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));

            JPanel butts1 = new JPanel();
            butts1.setLayout(new GridLayout(0,1));
            butts1.setPreferredSize(new Dimension(this.getWidth(),-300));

            JButton sortKurs = addComparator(createButton("Sortuj po punktach ECTS i nazwisku prowadzacego"),new KomparatorKursow(),"kurs");
            butts1.add(sortKurs);
            add(butts1);

            listModelKurs = new DefaultListModel<>();
            ArrayList<Kurs> kursy = new ArrayList<>(Dane.getInstance().getKursy());
            listModelKurs.addAll(kursy);
            JScrollPane scrollPane = lista(listModelKurs);
            add(scrollPane);

            JPanel butts2 = edycja("kursy");
            add(butts2);
        }
    }

    public static <T> JScrollPane lista(DefaultListModel<T> listModel)
    {
        JList<T> list = new JList<>(listModel);
        list.setFont(new Font("Monospaced",Font.BOLD,20));
        list.setForeground(Color.decode("#b8007a"));
        list.setBackground(Color.decode("#ffe4fa"));
        //strategia
        /*list.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String s = ((Osoba)list.getModel().getElementAt(list.getSelectedIndex())).wyswietlPlan();
                if(!s.equals(""))
                    JOptionPane.showMessageDialog(null,s);
            }
        });*/

        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(new LineBorder(Color.decode("#ffc4eb"),2,true));

        return scrollPane;
    }

    public static JButton createButton(String title)
    {
        JButton button = new JButton(title);
        button.setFocusable(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(Color.decode("#ffe4fa"));
        button.setBorder(new LineBorder(Color.decode("#ffc4eb"),2,false));
        button.setForeground(Color.decode("#b8007a"));
        button.setFont(new Font("Dialog",Font.PLAIN,18));

        button.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent evt) {
                if (button.getModel().isPressed()) {
                    button.setBackground(Color.decode("#fc60a8"));
                } else if (button.getModel().isRollover()) {
                    button.setBackground(Color.decode("#ffc4eb"));
                } else {
                    button.setBackground(Color.decode("#ffe4fa"));
                }
            }
        });

        return button;
    }

    private <T> JButton addComparator(JButton button,Comparator<T> komparator,String typ)
    {
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(typ.equals("kurs")) {
                    Collections.sort(Dane.getInstance().getKursy(), (Comparator<Kurs>) komparator);
                }
                else if(typ.equals("wszyscy")) {
                    Collections.sort(Dane.getInstance().getOsoby(), (Comparator<Osoba>) komparator);
                }
                else if(typ.equals("pracownicy")) {
                    Collections.sort(Dane.getInstance().getPracownicy(), (Comparator<Osoba>) komparator);
                }
                else if(typ.equals("studenci")) {
                    Collections.sort(Dane.getInstance().getStudenci(), (Comparator<Osoba>) komparator);
                }
                Dane.getInstance().powiadomObserwatorow();
            }
        }
        );

        return button;
    }

    private <T> JPanel edycja(String typ)
    {
        JPanel butts = new JPanel();
        butts.setLayout(new GridLayout(0,2));
        butts.setPreferredSize(new Dimension(this.getWidth(),-300));

        JButton dodaj = createButton("Dodaj");
        dodaj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(typ.equals("wszyscy"))
                {
                    JDialog wybor = new JDialog();
                    wybor.setTitle("Dodaj");
                    wybor.setLocationRelativeTo(null);
                    wybor.setSize(720,180);
                    wybor.setLayout(new GridLayout(0,3));
                    JButton pracownikBD = createButton("<html><center>Dodaj pracownika<br>badawczo-dydaktycznego</center></html>");
                    pracownikBD.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Dodaj(9);
                            wybor.dispose();
                        }
                    });
                    JButton pracownikA = createButton("<html><center>Dodaj pracownika<br>administracyjnego</center></html>");
                    pracownikA.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Dodaj(8);
                            wybor.dispose();
                        }
                    });
                    JButton student = createButton("Dodaj studenta");
                    student.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Dodaj(13);
                            wybor.dispose();
                        }
                    });
                    wybor.add(pracownikBD);
                    wybor.add(pracownikA);
                    wybor.add(student);
                    wybor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                    wybor.setVisible(true);
                }
                else if(typ.equals("pracownicy"))
                {
                    JDialog wybor = new JDialog();
                    wybor.setTitle("Dodaj pracownika");
                    wybor.setLocationRelativeTo(null);
                    wybor.setSize(480,180);
                    wybor.setLayout(new GridLayout(0,2));
                    JButton pracownikBD = createButton("<html><center>Dodaj pracownika<br>badawczo-dydaktycznego</center></html>");
                    pracownikBD.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Dodaj(9);
                            wybor.dispose();
                        }
                    });
                    JButton pracownikA = createButton("<html><center>Dodaj pracownika<br>administracyjnego</center></html>");
                    pracownikA.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Dodaj(8);
                            wybor.dispose();
                        }
                    });
                    wybor.add(pracownikBD);
                    wybor.add(pracownikA);
                    wybor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                    wybor.setVisible(true);
                }
                else if(typ.equals("studenci"))
                {
                    new Dialog_Dodaj(13);
                }
                else if(typ.equals("kursy")){
                    new Dialog_Dodaj(5);
                }
            }
        });
        JButton usun = createButton("Usun");
        usun.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(typ.equals("wszyscy"))
                {
                    JDialog wybor = new JDialog();
                    wybor.setTitle("Usuń");
                    wybor.setLocationRelativeTo(null);
                    wybor.setSize(480,180);
                    wybor.setLayout(new GridLayout(0,2));
                    JButton pracownik = createButton("Usuń pracownika");
                    pracownik.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Usun(9);
                            wybor.dispose();
                        }
                    });
                    JButton student = createButton("Usuń studenta");
                    student.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            new Dialog_Usun(13);
                            wybor.dispose();
                        }
                    });
                    wybor.add(pracownik);
                    wybor.add(student);
                    wybor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                    wybor.setVisible(true);
                }
                else if(typ.equals("pracownicy"))
                {
                    new Dialog_Usun(9);
                }
                else if(typ.equals("studenci"))
                {
                    new Dialog_Usun(13);
                }
                else if(typ.equals("kursy")){
                    new Dialog_Usun(5);
                }
            }
        });

        butts.add(dodaj);
        butts.add(usun);

        return butts;
    }

}

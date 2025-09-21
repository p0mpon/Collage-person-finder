package Serializacja;

import kursy.Kurs;
import osoby.Osoba;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class Serializacja {

    private static ArrayList<Osoba> osobyS = new ArrayList<>();
    private static ArrayList<Kurs> kursyS = new ArrayList<>();

    public static ArrayList<Osoba> getOsobyS()  {   return osobyS;  }

    public static ArrayList<Kurs> getKursyS()  {   return kursyS;  }

    public static void zapiszOsoby(ArrayList<Osoba> o)
    {
        if(!o.isEmpty()) {
            try (ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream("Osoby.file"))) {
                for (int i = 0; i < o.size(); i++) {
                    os.writeObject(o.get(i));
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else
            JOptionPane.showMessageDialog(null, "Nie znaleziono pliku");
    }

    public static void odczytajOsoby() {

        try (ObjectInputStream is = new ObjectInputStream(new FileInputStream("Osoby.file"))) {

            osobyS.clear();
            for(int i=0;i<50;i++)
            {
                osobyS.add(i,(Osoba) is.readObject());
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Koniec");
        }

    }

    public static void zapiszKursy(ArrayList<Kurs> k)
    {
        if(!k.isEmpty()) {
            try (ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream("Kursy.file"))) {
                for (int i = 0; i < k.size(); i++) {
                    os.writeObject(k.get(i));
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else
            JOptionPane.showMessageDialog(null, "Nie znaleziono pliku");
    }

    public static void odczytajKursy() {

        try (ObjectInputStream is = new ObjectInputStream(new FileInputStream("Kursy.file"))) {

            kursyS.clear();
            for (int i = 0; i < 25; i++) {
                kursyS.add(i, (Kurs) is.readObject());
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Koniec");
        }
    }

}

package funkcje;
import kursy.Kurs;
import osoby.*;

import java.util.ArrayList;

public class Funkcje_Wyswietlania {

    public static void wyswietlOsoby(ArrayList<Osoba> o)
    {
        if(!o.isEmpty()) {
            for (int i = 0; i < o.size(); i++) {
                System.out.print(o.get(i));
                System.out.print("\n");
            }
        }
        else
            System.out.print("Lista osob jest pusta!\n\n");
    }

    public static void wyswietlPracownikow(ArrayList<Pracownik_Uczelni> p)
    {
        if(!p.isEmpty()) {
            for (int i = 0; i < p.size(); i++) {
                p.get(i).getStan();
                System.out.print("\n");
            }
        }
        else
            System.out.print("Brak pracownikow do wyswietlenia\n\n");
    }

    public static void wyswietlStudentow(ArrayList<Student> s)
    {
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                s.get(i).getStan();
                System.out.print("\n");
            }
        }
        else
            System.out.print("Brak studentow do wyswietlenia\n\n");
    }

    public static void wyswietlKursy(ArrayList<Kurs> k)
    {
        if(!k.isEmpty()) {
            for (int i = 0; i < k.size(); i++) {
                k.get(i).getStan();
                System.out.print("\n");
            }
        }
        else
            System.out.print("Brak kursow do wyswietlenia\n\n");
    }

}

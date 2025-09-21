package funkcje;

import kursy.Kurs;
import osoby.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Fukncje_Dodawania {

    public static void dodajOsobe(ArrayList<Osoba> osoby, int dzialanie)
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("Podaj imie: ");
        String imie = scan.nextLine();
        System.out.print("Podaj nazwisko: ");
        String nazwisko = scan.nextLine();
        System.out.print("Podaj pesel: ");
        String pesel = scan.nextLine();
        System.out.print("Podaj wiek: ");
        int wiek = scan.nextInt();
        scan.nextLine();
        System.out.print("Podaj plec: ");
        char plec = scan.nextLine().charAt(0);

        if(dzialanie==1 || dzialanie==2)
        {
            System.out.print("Podaj stanowisko: ");
            String stanowisko = scan.nextLine();
            System.out.print("Podaj staz pracy: ");
            int stazPracy = scan.nextInt();
            System.out.print("Podaj pensje: ");
            int pensja = scan.nextInt();
            if(dzialanie==1)
            {
                System.out.print("Podaj liczbe nadgodzin: ");
                int nadgodziny = scan.nextInt();
                osoby.add(new Pracownik_Administracyjny(imie,nazwisko,pesel,wiek,plec,stanowisko,stazPracy,pensja,nadgodziny));
                System.out.print("Pomyslnie dodano pracownika administraycjnego\n\n");
            }
            else
            {
                System.out.print("Podaj liczbe publikacji: ");
                int publikacje = scan.nextInt();
                osoby.add(new Pracownik_Badawczo_Dydaktyczny(imie,nazwisko,pesel,wiek,plec,stanowisko,stazPracy,pensja,publikacje));
                System.out.print("Pomyslnie dodano pracownika badawczo-dydaktycznego\n\n");
            }
        }
        else
        {
            System.out.print("Podaj numer indeksu: ");
            String indeks = scan.nextLine();
            System.out.print("Podaj rok studiow: ");
            int rok = scan.nextInt();
            System.out.print("Czy jest uczestnikiem programu ERASMUS? ");
            boolean erasmus = scan.nextBoolean();
            System.out.print("Czy jest studentem I stopnia studiow? ");
            boolean Istopien = scan.nextBoolean();
            System.out.print("Czy jest studentem II stopnia studiow? ");
            boolean IIstopien = scan.nextBoolean();
            System.out.print("Czy jest studentem studiow stacjonarnych? ");
            boolean stacjonarne = scan.nextBoolean();
            System.out.print("Czy jest studentem studiow niestacjonarnych? ");
            boolean niestacjonarne = scan.nextBoolean();
            osoby.add(new Student(imie,nazwisko,pesel,wiek,plec,indeks,rok,erasmus,
                    Istopien,IIstopien,stacjonarne,niestacjonarne));
            System.out.print("Pomyslnie dodano studenta\n\n");
        }
    }

    public static void dodajKurs(ArrayList<Kurs> kursy)
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("Podaj nazwe kursu: ");
        String nazwa = scan.nextLine();
        System.out.print("Podaj typ kursu: ");
        String typ = scan.nextLine();
        System.out.print("Podaj imie i nazwisko prowadzacego kurs: ");
        String prowadzacy = scan.nextLine();
        System.out.print("Podaj liczbe punktow ECTS: ");
        int ects = scan.nextInt();
        kursy.add(new Kurs(nazwa,typ,prowadzacy,ects));
        System.out.print("Pomyslnie dodano kurs\n\n");
    }

}

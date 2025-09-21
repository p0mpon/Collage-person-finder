package funkcje;

import kursy.Kurs;
import osoby.Osoba;
import funkcje.Funkcje_Wyszukiwania;
import osoby.Pracownik_Uczelni;
import osoby.Student;

import java.util.ArrayList;
import java.util.HashSet;

public class Funkcje_Usuwania {

    //pracownicy
    public static void usunPracownikaPoNazwisku(ArrayList<Osoba> o, String nazwisko)
    {
        ArrayList<Pracownik_Uczelni> w = Funkcje_Wyszukiwania.wyszukajPracownikaPoNazwisku(o,nazwisko);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto pracownikow o nazwisku " + nazwisko + "\n");
    }

    public static void usunPracownikaPoImieniu(ArrayList<Osoba> o, String imie)
    {
        ArrayList<Pracownik_Uczelni> w = Funkcje_Wyszukiwania.wyszukajPracownikaPoImieniu(o,imie);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto pracownikow o imieniu " + imie + "\n");
    }

    public static void usunPracownikaPoStazuPracy(ArrayList<Osoba> o, int staz)
    {
        ArrayList<Pracownik_Uczelni> w = Funkcje_Wyszukiwania.wyszukajPracownikaPoStazuPracy(o,staz);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto pracownikow o " + staz + " letnim stazu pracy\n");
    }

    public static void usunPracownikaPoStanowisku(ArrayList<Osoba> o, String stanowisko)
    {
        ArrayList<Pracownik_Uczelni> w = Funkcje_Wyszukiwania.wyszukajPracownikaPoStanowisku(o,stanowisko);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto pracownikow o stanowisku " + stanowisko + "\n");
    }

    //studenci
    public static void usunStudentaPoNazwisku(ArrayList<Osoba> o, String nazwisko)
    {
        ArrayList<Student> w = Funkcje_Wyszukiwania.wyszukajStudentaPoNazwisku(o,nazwisko);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto studentow o nazwisku " + nazwisko + "\n");
    }

    public static void usunStudentaPoImieniu(ArrayList<Osoba> o, String imie)
    {
        ArrayList<Student> w = Funkcje_Wyszukiwania.wyszukajStudentaPoImieniu(o,imie);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto studentow o imieniu " + imie + "\n");
    }

    public static void usunStudentaPoNrIndeksu(ArrayList<Osoba> o, String indeks)
    {
        ArrayList<Student> w = Funkcje_Wyszukiwania.wyszukajStudentaPoIndeksie(o,indeks);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto studenta o numerze indeksu " + indeks + "\n");
    }

    public static void usunStudentaPoRokuStudiow(ArrayList<Osoba> o, int rok)
    {
        ArrayList<Student> w = Funkcje_Wyszukiwania.wyszukajStudentaPoRokuStudiow(o,rok);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< o.size();j++)
                if(o.get(j).toString().equals(w.get(i).toString())){
                    o.remove(j);
                    break;
                }
        System.out.print("Usunieto studentow na " + rok + " roku studiow\n");
    }

    //kursy
    public static void usunKursPoNazwie(ArrayList<Kurs> k, String nazwa)
    {
        ArrayList<Kurs> w = Funkcje_Wyszukiwania.wyszukajKursPoNazwie(k,nazwa);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< k.size();j++)
                if(k.get(j).toString().equals(w.get(i).toString())){
                    k.remove(j);
                    break;
                }
        System.out.print("Usunieto kursy o nazwie " + nazwa + "\n");
    }

    public static void usunKursPoProwadzacym(ArrayList<Kurs> k, String prowadzacy)
    {
        ArrayList<Kurs> w = Funkcje_Wyszukiwania.wyszukajKursPoProwadzacym(k,prowadzacy);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< k.size();j++)
                if(k.get(j).toString().equals(w.get(i).toString())){
                    k.remove(j);
                    break;
                }
        System.out.print("Usunieto kursy prowadzone przez " + prowadzacy + "\n");
    }

    public static void usunKursPoPunktachECTS(ArrayList<Kurs> k, int ects)
    {
        ArrayList<Kurs> w = Funkcje_Wyszukiwania.wyszukajKursPoPunktachECTS(k,ects);
        for(int i = 0 ; i < w.size() ; i++ )
            for(int j=0;j< k.size();j++)
                if(k.get(j).toString().equals(w.get(i).toString())){
                    k.remove(j);
                    break;
                }
        System.out.print("Usunieto kursy z " + ects + " punktami ECTS\n");
    }

    public static ArrayList<Osoba> usunDuplikaty(ArrayList<Osoba> o)
    {
        HashSet<Osoba> tmp = new HashSet<>(o);
        ArrayList<Osoba> result = new ArrayList<>(tmp);
        return result;
    }

}

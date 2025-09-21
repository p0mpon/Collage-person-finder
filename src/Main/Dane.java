package Main;

import Obserwator.*;
import funkcje.Funkcje_Sortowania;
import kursy.Kurs;
import osoby.Osoba;

import java.util.ArrayList;

import static Serializacja.Serializacja.*;

public class Dane implements Podmiot {

    private static Dane instance;
    private ArrayList<Osoba> osoby = new ArrayList<>();
    private ArrayList<Osoba> pracownicy = new ArrayList<>();
    private ArrayList<Osoba> studenci = new ArrayList<>();
    private ArrayList<Kurs> kursy = new ArrayList<>();

    public static Dane getInstance()
    {
        if (instance == null)
            instance = new Dane();
        return instance;
    }

    private Dane()
    {
        odczytajOsoby();
        osoby.addAll(getOsobyS());
        odczytajKursy();
        kursy.addAll(getKursyS());

        pracownicy.addAll(Funkcje_Sortowania.pracownicy(osoby));
        studenci.addAll(Funkcje_Sortowania.studenci(osoby));
    }

    private ArrayList<Obserwator> obserwatorzy = new ArrayList<>();

    public ArrayList<Obserwator> getObserwatorzy() { return obserwatorzy; }

    public void dodajObserwatora(Obserwator o)
    {
        obserwatorzy.add(o);
    }

    public void usunObserwatora(Obserwator o)
    {
        int i = obserwatorzy.indexOf(o);
        if(i>=0)
            obserwatorzy.remove(i);
    }

    public void powiadomObserwatorow()
    {
        if(pracownicy.size()!=Funkcje_Sortowania.pracownicy(osoby).size()) {
            pracownicy.clear();
            pracownicy.addAll(Funkcje_Sortowania.pracownicy(osoby));
        }
        if(studenci.size()!=Funkcje_Sortowania.studenci(osoby).size()) {
            studenci.clear();
            studenci.addAll(Funkcje_Sortowania.studenci(osoby));
        }
        for(int i=0;i<getObserwatorzy().size();i++)
        {
            Obserwator obs = (Obserwator) getObserwatorzy().get(i);
            obs.aktualizacja(osoby,pracownicy,studenci,kursy);
        }
    }

    public ArrayList<Osoba> getOsoby()
    {
        return osoby;
    }

    public void setOsoby(ArrayList<Osoba> o)
    {
        this.osoby = o;
    }

    public ArrayList<Osoba> getPracownicy() {
        return pracownicy;
    }

    public void setPracownicy(ArrayList<Osoba> pracownicy) {
        this.pracownicy = pracownicy;
    }

    public ArrayList<Osoba> getStudenci() {
        return studenci;
    }

    public void setStudenci(ArrayList<Osoba> studenci) {
        this.studenci = studenci;
    }

    public ArrayList<Kurs> getKursy() {
        return kursy;
    }

    public void setKursy(ArrayList<Kurs> kursy) {
        this.kursy = kursy;
    }
}

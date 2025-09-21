package Obserwator;

import kursy.Kurs;
import osoby.Osoba;

import java.util.ArrayList;

public interface Obserwator {

    //public void aktualizacja(int ocena, String imie, String nazwisko);

    public void aktualizacja(ArrayList<Osoba> osoby, ArrayList<Osoba> pracownicy, ArrayList<Osoba> studenci, ArrayList<Kurs> kursy);

}
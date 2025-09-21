package Komparatory;

import osoby.Osoba;

import java.util.Comparator;

public class KomparatorNazwiskiWieku implements Comparator<Osoba> {

    public int compare(Osoba o1, Osoba o2)
    {
        int result = o1.getNazwisko().compareTo(o2.getNazwisko());
        if(result==0)
            return -1*Integer.compare(o1.getWiek(),o2.getWiek());
        return result;
    }

}

package Komparatory;

import osoby.Osoba;

import java.util.Comparator;

public class KomparatorNazwiskiImion implements Comparator<Osoba> {

    public int compare(Osoba o1, Osoba o2)
    {
        int result = o1.getNazwisko().compareTo(o2.getNazwisko());
        if(result==0)
            return o1.getImie().compareTo(o2.getImie());
        return result;
    }

}

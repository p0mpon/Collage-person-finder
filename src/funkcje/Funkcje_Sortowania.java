package funkcje;

import kursy.Kurs;
import osoby.Osoba;
import osoby.Pracownik_Uczelni;
import osoby.Student;

import java.util.ArrayList;

public class Funkcje_Sortowania {

    public static ArrayList<Pracownik_Uczelni> pracownicy(ArrayList<Osoba> o)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        for(int i=0;i<o.size();i++)
            if(o.get(i) instanceof Pracownik_Uczelni)
                w.add((Pracownik_Uczelni) o.get(i));
        return w;
    }

    public static ArrayList<Student> studenci(ArrayList<Osoba> o)
    {
        ArrayList<Student> w = new ArrayList<>();
        for(int i=0;i<o.size();i++)
            if(o.get(i) instanceof Student)
                w.add((Student) o.get(i));
        return w;
    }

    public static ArrayList<Kurs> kursy(ArrayList<Osoba> o)
    {
        ArrayList<Kurs> w = new ArrayList<>();
        for(int i=0;i<o.size();i++)
            if(o.get(i) instanceof Student)
                for(int j=0;j<((Student) o.get(i)).getKursy().size();j++)
                    w.add(((Student) o.get(i)).getKursy().get(j));
        return w;
    }

}

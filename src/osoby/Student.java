package osoby;
import java.util.ArrayList;

import Obserwator.Obserwator;
import Obserwator.Podmiot;
import Strategia.Ma_Zajecia;
import kursy.Kurs;

public class Student extends Osoba implements Podmiot {

    private String nrIndeksu;
    private int rokStudiow;
    private boolean czyErasmus;
    private boolean czyIStopnia;
    private boolean czyIIStopnia;
    private boolean czyStacjonarne;
    private boolean czyNiestacjonarne;

    public Student(String imie, String nazwisko, String pesel, int wiek, char plec, String nrIndeksu, int rokStudiow,
                   boolean czyErasmus, boolean czyIStopnia, boolean czyIIStopnia, boolean czyStacjonarne, boolean czyNiestacjonarne)
    {
        super(imie, nazwisko, pesel, wiek, plec);
        this.nrIndeksu=nrIndeksu;
        this.rokStudiow=rokStudiow;
        this.czyErasmus=czyErasmus;
        this.czyIStopnia=czyIStopnia;
        this.czyIIStopnia=czyIIStopnia;
        this.czyStacjonarne=czyStacjonarne;
        this.czyNiestacjonarne=czyNiestacjonarne;

        plan = new Ma_Zajecia();
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Student)
           return nrIndeksu.equals(((Student)obj).getNrIndeksu());
        else
            return false;
    }

    @Override
    public int hashCode() {
        return nrIndeksu.hashCode();
    }

    public String toString()
    {
        String result = ", "+nrIndeksu+", "+rokStudiow;
        if(czyErasmus)
            result+=", ERASMUS";
        if(czyIStopnia)
            result+=", I stopień";
        if(czyIIStopnia)
            result+=", II stopień";
        if(czyStacjonarne)
            result+=", stacjonarne";
        if(czyNiestacjonarne)
            result+=", niestacjonarne";
        for(int i=0;i<kursy.size();i++)
            result+=", " + kursy.get(i).getNazwa();
        return super.toString()+result;
    }

    public void getStan()
    {
        System.out.print("////// Student //////\n");
        super.getStan();
        System.out.print("Nr indeksu: " + nrIndeksu + "\nRok studiow: " + rokStudiow + "\n");
        if(czyErasmus)
            System.out.print("Student jest uczestnikiem programu ERASMUS\n");
        if(czyIStopnia)
            System.out.print("I stopien studiow\n");
        if(czyIIStopnia)
            System.out.print("II stopien studiow\n");
        if(czyStacjonarne)
            System.out.print("Studia stacjonarne\n");
        if(czyNiestacjonarne)
            System.out.print("Studia niestacjonarne\n");
    }

    ArrayList<Kurs> kursy = new ArrayList<Kurs>();

    public void dodajKurs(Kurs k)
    {
        kursy.add(k);
    }

    public ArrayList<Kurs> getKursy() {    return kursy;    }

    private ArrayList<Integer> oceny = new ArrayList<>();

    public void dodajOcene(int ocena)
    {
        oceny.add(ocena);
        powiadomObserwatorow();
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
        for(int i=0;i<getObserwatorzy().size();i++)
        {
            Obserwator obs = (Obserwator) getObserwatorzy().get(i);
            //obs.aktualizacja(oceny.getLast(),getImie(),getNazwisko());
        }
    }

    public String getNrIndeksu() {    return nrIndeksu;    }
    public int getRokStudiow() {    return rokStudiow;    }
    public boolean getCzyErasmus() {    return czyErasmus;    }
    public boolean getCzyIStopnia() {    return czyIStopnia;    }
    public boolean getCzyIIStopnia() {    return czyIIStopnia;    }
    public boolean getCzyStacjonarne() {    return czyStacjonarne;    }
    public boolean getCzyNiestacjonarne() {    return czyNiestacjonarne;    }

    public void setNrIndeksu(String nrIndeksu) {    this.nrIndeksu=nrIndeksu;   }
    public void setRokStudiow(int rokStudiow) {    this.rokStudiow=rokStudiow;   }
    public void setCzyErasmus(boolean czyErasmus) {    this.czyErasmus=czyErasmus;   }
    public void setCzyIStopnia(boolean czyIStopnia) {    this.czyIStopnia=czyIStopnia;   }
    public void setCzyIIStopnia(boolean czyIIStopnia) {    this.czyIIStopnia=czyIIStopnia;   }
    public void setCzyStacjonarne(boolean czyStacjonarne) {    this.czyStacjonarne=czyStacjonarne;   }
    public void setCzyNiestacjonarne(boolean czyNiestacjonarne) {    this.czyNiestacjonarne=czyNiestacjonarne;   }

}

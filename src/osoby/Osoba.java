package osoby;

import Strategia.Plan_Zajec;

import java.io.Serializable;

public abstract class Osoba implements Serializable {

    private static final long serialVersionUID = -4173809625942836310L;

    private String imie;
    private String nazwisko;
    private String pesel;
    private int wiek;
    private char plec;

    public Osoba(String imie, String nazwisko, String pesel, int wiek, char plec)
    {
        this.imie=imie;
        this.nazwisko=nazwisko;
        this.pesel=pesel;
        this.wiek=wiek;
        this.plec=plec;
    }

    protected Plan_Zajec plan;

    public String wyswietlPlan()
    {
        return plan.nastepneZajecia();
    }

    public String toString()
    {
        return nazwisko+", "+imie+", "+pesel+", "+wiek+", "+plec;
    }
    public void getStan()
    {
        System.out.print("Imie: " + imie + "\nNazwisko: " + nazwisko + "\nPesel: " + pesel + "\nWiek: " + wiek +
                "\nPlec: " + plec + "\n");
    }

    public String getImie() {   return imie;   }
    public String getNazwisko() {   return nazwisko;   }
    public String getPesel() {   return pesel;   }
    public int getWiek() {   return wiek;   }
    public char getPlec() {   return plec;   }

    public void setImie(String imie) {    this.imie=imie;   }
    public void setNazwisko(String nazwisko) {    this.nazwisko=nazwisko;   }
    public void setPesel(String pesel) {    this.pesel=pesel;   }
    public void setWiek(int wiek) {    this.wiek=wiek;   }
    public void setPlec(char plec) {    this.plec=plec;   }


}

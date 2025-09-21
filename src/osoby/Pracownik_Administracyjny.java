package osoby;

import Strategia.Nie_Ma_Zajec;

public class Pracownik_Administracyjny extends Pracownik_Uczelni{

    private int liczbaNadgodzin;

    public Pracownik_Administracyjny(String imie, String nazwisko, String pesel, int wiek, char plec, String stanowisko,
                             int stazPracy, int pensja, int liczbaNadgodzin)
    {
        super(imie, nazwisko, pesel, wiek, plec, stanowisko,stazPracy, pensja);
        this.liczbaNadgodzin=liczbaNadgodzin;

        plan = new Nie_Ma_Zajec();
    }

    public String toString()
    {
        return super.toString()+", "+liczbaNadgodzin;
    }

    public void getStan()
    {
        if(getStanowisko()!=null) {
            System.out.print("////// Pracownik administacyjny //////\n");
            super.getStan();
            System.out.print("Liczba nadgodzin: " + liczbaNadgodzin + "\n");
        }
    }

    public int getLiczbaNadgodzin() {   return liczbaNadgodzin;   }
    public void setLiczbaNadgodzin(int liczbaNadgodzin) {    this.liczbaNadgodzin=liczbaNadgodzin;    }

}

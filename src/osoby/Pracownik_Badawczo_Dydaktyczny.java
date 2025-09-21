package osoby;

import Strategia.Ma_Zajecia;

public class Pracownik_Badawczo_Dydaktyczny extends Pracownik_Uczelni {

    private int liczbaPublikacji;

    public Pracownik_Badawczo_Dydaktyczny(String imie, String nazwisko, String pesel, int wiek, char plec, String stanowisko,
                                          int stazPracy, int pensja, int liczbaPublikacji)
    {
        super(imie, nazwisko, pesel, wiek, plec, stanowisko, stazPracy, pensja);
        this.liczbaPublikacji=liczbaPublikacji;

        plan = new Ma_Zajecia();
    }

    public String toString()
    {
        return super.toString()+", "+liczbaPublikacji;
    }

    public void getStan()
    {
        if(getStanowisko()!=null) {
            System.out.print("////// Pracownik badawczo-dydaktyczny //////\n");
            super.getStan();
            System.out.print("Liczba publikacji: " + liczbaPublikacji + "\n");
        }
    }
    public int getLiczbaPublikacji() {    return liczbaPublikacji;    }
    public void setLiczbaPublikacji() {    this.liczbaPublikacji=liczbaPublikacji;    }

}

package osoby;

public abstract class Pracownik_Uczelni extends Osoba {

    private String stanowisko;
    private int stazPracy;
    private int pensja;

    public Pracownik_Uczelni(String imie, String nazwisko, String pesel, int wiek, char plec, String stanowisko,
                             int stazPracy, int pensja)
    {
        super(imie, nazwisko, pesel, wiek, plec);
        this.stanowisko=stanowisko;
        this.stazPracy=stazPracy;
        this.pensja=pensja;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Pracownik_Uczelni)
            return getPesel().equals(((Pracownik_Uczelni)obj).getPesel());
        else
            return false;
    }

    @Override
    public int hashCode() {
        return getPesel().hashCode();
    }

    public String toString()
    {
        return super.toString()+", "+stanowisko+", "+stazPracy+", "+pensja;
    }

    public void getStan()
    {
        if(stanowisko!=null) {
            super.getStan();
            System.out.print("Stanowisko: " + stanowisko + "\nStaz pracy: " + stazPracy + "\nPensja: " + pensja + "\n");
        }
    }

    public String getStanowisko() {    return stanowisko;   }
    public int getStazPracy() {    return stazPracy;   }
    public int getPensja() {    return pensja;   }

    public void setStanowisko(String stanowisko) { this.stanowisko=stanowisko; }
    public void setStazPracy(int stazPracy) {    this.stazPracy=stazPracy;     }
    public void setPensja(int pensja) {    this.pensja=pensja;     }

}

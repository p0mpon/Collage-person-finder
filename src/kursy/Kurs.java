package kursy;

import java.io.Serializable;

public class Kurs implements Serializable {

    private static final long serialVersionUID = 6473129380223451748L;

    private String nazwa;
    private String typ;
    private String prowadzacy;
    private int punktyECTS;

    public Kurs(String nazwa, String typ, String prowadzacy, int punktyECTS)
    {
        this.nazwa=nazwa;
        this.typ=typ;
        this.prowadzacy=prowadzacy;
        this.punktyECTS=punktyECTS;
    }

    public String toString()
    {
        return nazwa+", "+typ+", "+prowadzacy+", "+punktyECTS;
    }

    public void getStan()
    {
        System.out.print(nazwa + ", " + typ + ", " + prowadzacy + ", " + punktyECTS + "pkt ECTS");
    }

    public String getNazwa() {    return nazwa;    }
    public String getTyp() {    return typ;    }
    public String getProwadzacy() {    return prowadzacy;    }
    public int getPunktyECTS() {    return punktyECTS;    }

    public void setNazwa(String nazwa) {    this.nazwa=nazwa;    }
    public void setProwadzacy(String prowadzacy) {    this.prowadzacy=prowadzacy;    }
    public void setPunktyECTS(int punktyECTS) {    this.punktyECTS=punktyECTS;    }

}

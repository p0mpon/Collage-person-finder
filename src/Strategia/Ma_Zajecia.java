package Strategia;

import java.io.Serializable;
import java.util.Random;

public class Ma_Zajecia implements Plan_Zajec, Serializable {

    public String nastepneZajecia()
    {
        Random r = new Random();
        String nazwa = "";
        int sala = r.nextInt(4);

        switch(sala)
        {
            case 0:
            {
                nazwa = "Programowanie";
                break;
            }
            case 1:
            {
                nazwa = "Logika";
                break;
            }
            case 2:
            {
                nazwa = "Algebra";
                break;
            }
            case 3:
            {
                nazwa = "Fizyka";
                break;
            }
        }

        return "Nastepne zajecia to " + nazwa + " w sali nr " + sala + "\n";
    }

}

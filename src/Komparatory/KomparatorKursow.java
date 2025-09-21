package Komparatory;

import kursy.Kurs;
import java.util.Comparator;

public class KomparatorKursow implements Comparator<Kurs>{

    public int compare(Kurs k1, Kurs k2)
    {
        int result = Integer.compare(k1.getPunktyECTS(),k2.getPunktyECTS());
        if(result==0)
            return k1.getProwadzacy().compareTo(k2.getProwadzacy());
        return result;
    }

}

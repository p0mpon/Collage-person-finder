package funkcje;
import kursy.Kurs;
import osoby.*;

import java.util.ArrayList;

public class Funkcje_Wyszukiwania {

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoNazwisku(ArrayList<Osoba> s, String nazwisko)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Uczelni) {
                    if (s.get(i).getNazwisko().equals(nazwisko))
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika o nazwisku " + nazwisko + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika o nazwisku " + nazwisko + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow o nazwisku " + nazwisko + "\n");
        return w;
    }

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoImieniu(ArrayList<Osoba> s, String imie)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Uczelni) {
                    if (s.get(i).getImie().equals(imie))
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika o imieniu " + imie + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika o imieniu " + imie + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow o imieniu " + imie + "\n");
        return w;
    }

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoStanowisku(ArrayList<Osoba> s, String stanowisko)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Uczelni) {
                    if (((Pracownik_Uczelni) s.get(i)).getStanowisko().equals(stanowisko))
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika na stanowisku " + stanowisko + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika na stanowisku " + stanowisko + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow na stanowisku " + stanowisko + "\n");
        return w;
    }

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoStazuPracy(ArrayList<Osoba> s, int staz)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Uczelni) {
                    if (((Pracownik_Uczelni) s.get(i)).getStazPracy()==staz)
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika o " + staz + " letnim stazu pracy\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika o " + staz + " letnim stazu pracy\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow o " + staz + " letnim stazu pracy\n");
        return w;
    }

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoPensji(ArrayList<Osoba> s, int pensja)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Uczelni) {
                    if (((Pracownik_Uczelni) s.get(i)).getPensja()==pensja)
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika o pensji " + pensja + "zl\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika o pensji " + pensja + "zl\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow o pensji " + pensja + "zl\n");
        return w;
    }

    public static ArrayList<Pracownik_Uczelni> wyszukajPracownikaPoNadgodzinach(ArrayList<Osoba> s, int nadgodziny)
    {
        ArrayList<Pracownik_Uczelni> w = new ArrayList<>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Pracownik_Administracyjny) {
                    if (((Pracownik_Administracyjny) s.get(i)).getLiczbaNadgodzin()==nadgodziny)
                        w.add((Pracownik_Uczelni) s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego pracownika o " + nadgodziny + " nadgodzinach\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 pracownika o " + nadgodziny + " nadgodzinach\n");
        else
            System.out.print("Wyszukano " + w.size() + " pracownikow o " + nadgodziny + " nadgodzinach\n");
        return w;
    }

    public static ArrayList<Student> wyszukajStudentaPoNazwisku(ArrayList<Osoba> s, String nazwisko)
    {
        ArrayList<Student> w = new ArrayList<Student>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Student) {
                    if (s.get(i).getNazwisko().equals(nazwisko))
                        w.add((Student)s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego studenta o nazwisku " + nazwisko + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 studenta o nazwisku " + nazwisko + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " studentow o nazwisku " + nazwisko + "\n");
        return w;
    }

    public static ArrayList<Student> wyszukajStudentaPoImieniu(ArrayList<Osoba> s, String imie)
    {
        ArrayList<Student> w = new ArrayList<Student>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Student) {
                    if (s.get(i).getImie().equals(imie))
                        w.add((Student)s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego studenta o imieniu " + imie + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 studenta o imieniu " + imie + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " studentow o imieniu " + imie + "\n");
        return w;
    }

    public static ArrayList<Student> wyszukajStudentaPoIndeksie(ArrayList<Osoba> s, String indeks)
    {
        ArrayList<Student> w = new ArrayList<Student>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Student) {
                    if (((Student) s.get(i)).getNrIndeksu().equals(indeks))
                        w.add((Student)s.get(i));
                }
            }
        }
        return w;
    }

    public static ArrayList<Student> wyszukajStudentaPoRokuStudiow(ArrayList<Osoba> s, int rok)
    {
        ArrayList<Student> w = new ArrayList<Student>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Student) {
                    if (((Student) s.get(i)).getRokStudiow()==rok)
                        w.add((Student)s.get(i));
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego studenta na " + rok + " roku studiow\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 studenta na " + rok + " roku studiow\n");
        else
            System.out.print("Wyszukano " + w.size() + " studentow na " + rok + " roku studiow\n");
        return w;
    }

    public static ArrayList<Student> wyszukajStudentaPoNazwieKursu(ArrayList<Osoba> s, String nazwa)
    {
        ArrayList<Student> w = new ArrayList<Student>();
        if(!s.isEmpty()) {
            for (int i = 0; i < s.size(); i++) {
                if(s.get(i) instanceof Student) {
                    for(int j=0;j<((Student) s.get(i)).getKursy().size();j++)
                        if (((Student) s.get(i)).getKursy().get(j).getNazwa().equals(nazwa)) {
                            w.add((Student) s.get(i));
                            j=((Student) s.get(i)).getKursy().size();
                        }
                }
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego studenta z kursem o nazwie " + nazwa + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 studenta z kursem o nazwie " + nazwa + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " studentow z kursem o nazwie " + nazwa + "\n");
        return w;
    }

    public static ArrayList<Kurs> wyszukajKursPoNazwie(ArrayList<Kurs> k,String nazwa)
    {
        ArrayList<Kurs> w = new ArrayList<Kurs>();
        if(!k.isEmpty()) {
            for (int i = 0; i < k.size(); i++) {
                if (k.get(i).getNazwa().equals(nazwa))
                    w.add(k.get(i));
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego kursu o nazwie " + nazwa + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 kurs o nazwie " + nazwa + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " kursy o nazwie " + nazwa + "\n");
        return w;
    }

    public static ArrayList<Kurs> wyszukajKursPoTypie(ArrayList<Kurs> k,String typ)
    {
        ArrayList<Kurs> w = new ArrayList<Kurs>();
        if(!k.isEmpty()) {
            for (int i = 0; i < k.size(); i++) {
                if (k.get(i).getTyp().equals(typ))
                    w.add(k.get(i));
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego kursu typu " + typ + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 kurs typu " + typ + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " kursy typu " + typ + "\n");
        return w;
    }

    public static ArrayList<Kurs> wyszukajKursPoProwadzacym(ArrayList<Kurs> k,String prowadzacy)
    {
        ArrayList<Kurs> w = new ArrayList<Kurs>();
        if(!k.isEmpty()) {
            for (int i = 0; i < k.size(); i++) {
                if (k.get(i).getProwadzacy().equals(prowadzacy))
                    w.add(k.get(i));
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego kursu z prowadzacym " + prowadzacy + "\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 kurs z prowadzacym " + prowadzacy + "\n");
        else
            System.out.print("Wyszukano " + w.size() + " kursy z prowadzacym " + prowadzacy + "\n");
        return w;
    }

    public static ArrayList<Kurs> wyszukajKursPoPunktachECTS(ArrayList<Kurs> k,int ects)
    {
        ArrayList<Kurs> w = new ArrayList<Kurs>();
        if(!k.isEmpty()) {
            for (int i = 0; i < k.size(); i++) {
                if (k.get(i).getPunktyECTS()==ects)
                    w.add(k.get(i));
            }
        }
        if(w.size()==0)
            System.out.print("Nie znaleziono zadnego kursu z " + ects + " punktami ects\n");
        else if(w.size()==1)
            System.out.print("Wyszukano 1 kurs z " + ects + " punktami ects\n");
        else
            System.out.print("Wyszukano " + w.size() + " kursy z " + ects + " punktami ects\n");
        return w;
    }

    public static <T> ArrayList<T> wyszukajDuplikaty(ArrayList<T> z,ArrayList<T> bez)
    {
        ArrayList<T> result = new ArrayList<>();
        for(int i = 0 ; i<z.size() ; i++) {
            int j=0;
            for (int k = 0 ; k < bez.size() ; k++)
                if (!z.get(i).toString().equals(bez.get(k).toString()))
                    j++;
            if(j==bez.size())
                result.add(z.get(i));
        }

        return result;
    }

}

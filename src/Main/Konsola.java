package Main;
import funkcje.*;
import osoby.*;
import java.util.ArrayList;
import kursy.Kurs;
import java.util.Scanner;

public class Konsola {

    public static void main(String[] args) {

        ArrayList<Osoba> osoby = new ArrayList<>();
        ArrayList<Kurs> kursy = new ArrayList<>();

        ArrayList<Pracownik_Uczelni> szukaniPracownicy;
        ArrayList<Student> szukaniStudenci;
        ArrayList<Kurs> szukaneKursy;
        Student szukanyStudent;

        boolean kontynuuj = true;

        Scanner scan = new Scanner(System.in);

        while(kontynuuj) {
            System.out.print("Wybierz dzialanie\n" +
                    "1 - dodawanie\n" +
                    "2 - wyswietlanie\n" +
                    "3 - wyszukiwanie\n" +
                    "4 - zakoncz\n");
            int dzialanie = scan.nextInt();
            switch (dzialanie) {
                case 1: {
                    System.out.print("Kogo/co chcesz dodac?\n" +
                            "1 - pracownika administracyjnego\n" +
                            "2 - pracownika badawczo-dydaktycznego\n" +
                            "3 - studenta\n" +
                            "4 - kurs\n" +
                            "5 - zaniechaj\n");
                    int dodawanie = scan.nextInt();
                    if (dodawanie >= 1 && dodawanie <= 3) {
                        Fukncje_Dodawania.dodajOsobe(osoby, dodawanie);
                    } else if (dodawanie == 4)
                        Fukncje_Dodawania.dodajKurs(kursy);
                    else if(dodawanie!=5)
                        System.out.print("Bledne dane\n");
                    break;
                }
                case 2: {
                    System.out.print("Co chcesz wyswietlic?\n" +
                            "1 - wszystkie osoby\n" +
                            "2 - wszystkich pracownikow\n" +
                            "3 - wszystkich studentow\n" +
                            "4 - wszystkie kursy\n" +
                            "5 - zaniechaj\n");
                    int wyswietlanie = scan.nextInt();
                    switch (wyswietlanie) {
                        case 1: {
                            Funkcje_Wyswietlania.wyswietlOsoby(osoby);
                            break;
                        }
                        case 2: {
                            Funkcje_Wyswietlania.wyswietlPracownikow(Funkcje_Sortowania.pracownicy(osoby));
                            break;
                        }
                        case 3: {
                            Funkcje_Wyswietlania.wyswietlStudentow(Funkcje_Sortowania.studenci(osoby));
                            break;
                        }
                        case 4: {
                            Funkcje_Wyswietlania.wyswietlKursy(kursy);
                            break;
                        }
                        case 5:
                            break;
                        default: {
                            System.out.print("Bledne dane\n");
                            break;
                        }
                    }
                    break;
                }
                case 3:
                {
                    System.out.print("Kogo/co chcesz wyszukac?\n" +
                            "1 - pracownika\n" +
                            "2 - studenta\n" +
                            "3 - kurs\n" +
                            "4 - zaniechaj\n");
                    int wyszukiwanie = scan.nextInt();
                    switch(wyszukiwanie)
                    {
                        case 1:
                        {
                            System.out.print("Po czym chcesz wyszukac pracownika?\n" +
                                    "1 - imieniu\n" +
                                    "2 - nazwisku\n" +
                                    "3 - stanowisku\n" +
                                    "4 - stazu pracy\n" +
                                    "5 - pensji\n" +
                                    "6 - nadgodzinach\n" +
                                    "7 - zaniechaj\n");
                            int kryterium = scan.nextInt();
                            switch(kryterium)
                            {
                                case 1:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj imie: ");
                                    String imie = scan.nextLine();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoImieniu(osoby,imie);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 2:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj nazwisko: ");
                                    String nazwisko = scan.nextLine();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoNazwisku(osoby,nazwisko);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 3:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj stanowisko: ");
                                    String stanowisko = scan.nextLine();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoStanowisku(osoby,stanowisko);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 4:
                                {
                                    System.out.print("Podaj staz pracy: ");
                                    int staz = scan.nextInt();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoStazuPracy(osoby,staz);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 5:
                                {
                                    System.out.print("Podaj pensje: ");
                                    int pensja = scan.nextInt();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoPensji(osoby,pensja);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 6:
                                {
                                    System.out.print("Podaj nadgodziny: ");
                                    int nadgodziny = scan.nextInt();
                                    szukaniPracownicy=Funkcje_Wyszukiwania.wyszukajPracownikaPoNadgodzinach(osoby,nadgodziny);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlPracownikow(szukaniPracownicy);
                                    break;
                                }
                                case 7:
                                    break;
                                default:
                                {
                                    System.out.print("Bledne dane\n");
                                    break;
                                }
                            }
                            break;
                        }
                        case 2:
                        {
                            System.out.print("Po czym chcesz wyszukac studenta?\n" +
                                    "1 - imieniu\n" +
                                    "2 - nazwisku\n" +
                                    "3 - numerze indeksu\n" +
                                    "4 - roku studiow\n" +
                                    "5 - nazwie kursu\n" +
                                    "6 - zaniechaj\n");
                            int kryterium = scan.nextInt();
                            switch(kryterium)
                            {
                                case 1:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj imie: ");
                                    String imie = scan.nextLine();
                                    szukaniStudenci=Funkcje_Wyszukiwania.wyszukajStudentaPoImieniu(osoby,imie);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlStudentow(szukaniStudenci);
                                    break;
                                }
                                case 2:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj nazwisko: ");
                                    String nazwisko = scan.nextLine();
                                    szukaniStudenci=Funkcje_Wyszukiwania.wyszukajStudentaPoNazwisku(osoby,nazwisko);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlStudentow(szukaniStudenci);
                                    break;
                                }
                                case 3:
                                {
                                    /*scan.nextLine();
                                    System.out.print("Podaj numer indeksu: ");
                                    String indeks = scan.nextLine();
                                    szukanyStudent=Funkcje_Wyszukiwania.wyszukajStudentaPoIndeksie(osoby,indeks);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        if(szukanyStudent!=null)
                                            szukanyStudent.getStan();
                                    break;*/
                                }
                                case 4:
                                {
                                    System.out.print("Podaj rok studiow: ");
                                    int rok = scan.nextInt();
                                    szukaniStudenci=Funkcje_Wyszukiwania.wyszukajStudentaPoRokuStudiow(osoby,rok);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlStudentow(szukaniStudenci);
                                    break;
                                }
                                case 5:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj nazwe kursu: ");
                                    String kurs = scan.nextLine();
                                    szukaniStudenci=Funkcje_Wyszukiwania.wyszukajStudentaPoNazwieKursu(osoby,kurs);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlStudentow(szukaniStudenci);
                                    break;
                                }
                                case 6:
                                    break;
                                default:
                                {
                                    System.out.print("Bledne dane\n");
                                    break;
                                }
                            }
                            break;
                        }
                        case 3:
                        {
                            System.out.print("Po czym chcesz wyszukac kurs?\n" +
                                    "1 - nazwie\n" +
                                    "2 - typie\n" +
                                    "3 - prowadzacym\n" +
                                    "4 - punktach ects\n" +
                                    "5 - zaniechaj\n");
                            int kryterium = scan.nextInt();
                            switch(kryterium)
                            {
                                case 1:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj nazwe: ");
                                    String nazwa = scan.nextLine();
                                    szukaneKursy=Funkcje_Wyszukiwania.wyszukajKursPoNazwie(kursy,nazwa);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlKursy(szukaneKursy);
                                    break;
                                }
                                case 2:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj typ: ");
                                    String typ = scan.nextLine();
                                    szukaneKursy=Funkcje_Wyszukiwania.wyszukajKursPoTypie(kursy,typ);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlKursy(szukaneKursy);
                                    break;
                                }
                                case 3:
                                {
                                    scan.nextLine();
                                    System.out.print("Podaj imie i nazwisko prowadzacego: ");
                                    String prowadzacy = scan.nextLine();
                                    szukaneKursy=Funkcje_Wyszukiwania.wyszukajKursPoProwadzacym(kursy,prowadzacy);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlKursy(szukaneKursy);
                                    break;
                                }
                                case 4:
                                {
                                    System.out.print("Podaj liczbe punktow ECTS: ");
                                    int ects = scan.nextInt();
                                    szukaneKursy=Funkcje_Wyszukiwania.wyszukajKursPoPunktachECTS(kursy,ects);
                                    System.out.print("Wyswietlic wyniki? ");
                                    boolean wybor = scan.nextBoolean();
                                    if(wybor)
                                        Funkcje_Wyswietlania.wyswietlKursy(szukaneKursy);
                                    break;
                                }
                                case 5: break;
                                default:
                                {
                                    System.out.print("Bledne dane\n");
                                    break;
                                }
                            }
                            break;
                        }
                        case 4:
                            break;
                        default:
                        {
                            System.out.print("Bledne dane\n");
                            break;
                        }
                    }
                    break;
                }
                case 4: {
                    kontynuuj = false;
                    break;
                }
                default: {
                    System.out.print("wybrano zle dzialanie, sprobuj ponownie\n");
                    break;
                }
            }
        }
    }

}

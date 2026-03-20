package Piemonte;

import Piemonte.interfaces.Genere;

public class Main {

    public static void main(String[] args) {
        Collezione collezione1 = new Collezione();
        Collezione collezione2 = new Collezione();
        Videogiochi videogiochi1 = new Videogiochi(10, "League of Legends", 2009, 10.90, "PC", 20, Genere.MOBA);
        Videogiochi videogiochi2 = new Videogiochi(11, "World of Warcraft", 2004, 59.99, "PC", 1000000, Genere.MMO);
        Videogiochi nuovoGioco = new Videogiochi(12, "Elden Ring", 2022, 39.99, "PS5", 120, Genere.SOULSLIKE);
        GiochiDaTavolo giochiDaTavolo1 = new GiochiDaTavolo(20, "Monopoly", 1936, 35.00, 4, 2);
        collezione1.aggiungiGioco(videogiochi1);
        collezione1.aggiungiGioco(videogiochi2);
        collezione2.aggiungiGioco(giochiDaTavolo1);
        //  System.out.println(collezione1);
        // System.out.println(collezione2);

        collezione1.trovaGioco(videogiochi1);

        collezione1.ricercaPerPrezzo(12); // ho voluto provare a farlo anche con lo Scanner

        collezione2.ricercaPerNumeroGiocatori(11);

        collezione1.rimuoviPerID(10);
        // System.out.println(collezione1);

        collezione1.rimpiazzaElementoPerID(11, nuovoGioco);
        // System.out.println(collezione1);


    }
}

package Piemonte;

import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.Stream;

public class Collezione {
    HashMap<Integer, Gioco> giocoHashMap = new HashMap<>();
    HashMap<Integer, GiochiDaTavolo> giochiDaTavolo = new HashMap<>();

    @Override
    public String toString() {
        return "Collezione{" +
                "giocoHashMap=" + giocoHashMap +
                ", giochiDaTavolo=" + giochiDaTavolo +
                '}';
    }

    // 1) AGGIUNTA ELEMENTO
    public void aggiungiGioco(Gioco gioco) {
        giocoHashMap.put(gioco.getIdGioco(), gioco);
        {
            System.out.println("Gioco aggiunto: " + gioco.getIdGioco());
        }

    }

    // 2) RICERCA PER ID
    public void trovaGioco(Gioco gioco) {
        giocoHashMap.get(gioco.getIdGioco());
        {
            System.out.println("ID del gioco cercato: " + gioco.getIdGioco());
        }
    }

    // 3) RICERCA PER PREZZO
    public void ricercaPerPrezzo(double prezzo) {
        Scanner scanner = new Scanner(System.in); // vorrei provarlo anche con lo Scanner
        System.out.println("Inserisci il prezzo massimo dei giochi che vuoi mostrato");
        int prezzoInserito = Integer.parseInt(scanner.nextLine());
        Stream<Gioco> ricercaPerPrezzo = giocoHashMap.values().stream().filter(gioco -> gioco.getPrezzo() < prezzoInserito);
        ricercaPerPrezzo.forEach(gioco -> System.out.println(gioco));
    }

    // 4) RICERCA PER NUMERO DI GIOCATORI
    public void ricercaPerNumeroGiocatori(int numGiocatori) {
        int giocatoriInserito = numGiocatori;
        Stream<GiochiDaTavolo> ricercaPerNumeroGiocatori = giochiDaTavolo.values().stream().filter(gioco -> gioco.getNumeroDiGiocatori() == giocatoriInserito);
    }

    // 5) RIMOZIONE DI UN ELEMENTO DATO UN CODICE ID
    public void rimuoviPerID(int id) {
        if (giocoHashMap.containsKey(id)) {
            giocoHashMap.remove(id);
            System.out.println("Il gioco con ID " + id + " è stato eliminato");
        } else {
            System.out.println("Il gioco non esiste");
        }

    }

    // 6) AGGIORNAMENTO DI UN ELEMENTO DATO L'ID
    public void rimpiazzaElementoPerID(int id, Gioco nuovoGiocgo) {
        if (giocoHashMap.containsKey(id)) {
            giocoHashMap.replace(id, nuovoGiocgo);
            System.out.println("Gioco con ID " + id + " è stato rimpiazzato");
        } else {
            System.out.println("Il gioco non esiste");
        }

    }

    // 7) STATISTICHE DELLA COLLEZIONE
    // ???
}

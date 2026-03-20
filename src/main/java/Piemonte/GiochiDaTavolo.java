package Piemonte;

public class GiochiDaTavolo extends Gioco {
    private int numeroDiGiocatori;
    private int durataMediaPartita;

    public GiochiDaTavolo(int idGioco, String titolo, int annoPubblicazione, double prezzo, int numeroDiGiocatori, int durataMediaPartita) {
        super(idGioco, titolo, annoPubblicazione, prezzo);
        if (numeroDiGiocatori >= 2 && numeroDiGiocatori <= 10) {
            this.numeroDiGiocatori = numeroDiGiocatori;
        } else {
            System.out.println("Numeri giocatori non validi -> (range da 2 a 10)");
        }
        this.durataMediaPartita = durataMediaPartita;
    }

    public int getNumeroDiGiocatori() {
        return numeroDiGiocatori;
    }

    public int getDurataMediaPartita() {
        return durataMediaPartita;
    }

    @Override
    public String toString() {
        return super.toString() + "GiochiDaTavolo{" +
                "numeroDiGiocatori=" + numeroDiGiocatori +
                ", durataMediaPartita=" + durataMediaPartita +
                '}';
    }
}

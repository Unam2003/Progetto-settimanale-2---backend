package Piemonte;

import Piemonte.interfaces.Genere;

public class Videogiochi extends Gioco {
    private String piattaforma;
    private int durataDiGioco;
    private Genere genere;

    public Videogiochi(int idGioco, String titolo, int annoPubblicazione, double prezzo, String piattaforma, int durataGioco, Genere genere) {
        super(idGioco, titolo, annoPubblicazione, prezzo);
        this.piattaforma = piattaforma;
        this.durataDiGioco = durataGioco;
        this.genere = genere;
    }

    public String getPiattaforma() {
        return piattaforma;
    }

    public int getDurataDiGioco() {
        return durataDiGioco;
    }

    public Genere getGenere() {
        return genere;
    }

    @Override
    public String toString() {
        return super.toString() + "Videogioco{" +
                "piattaforma='" + piattaforma + '\'' +
                ", durataDiGioco=" + durataDiGioco +
                ", genere=" + genere +
                '}';
    }

}

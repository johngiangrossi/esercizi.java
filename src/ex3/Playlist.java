package ex3;

import java.util.ArrayList;
import java.util.Iterator;

public class Playlist {

    // fields
    private ArrayList<Canzone> brani;

    // costruttore
    public Playlist() {
        this.brani = new ArrayList<>();
    }
    
    // metodi
    public void aggiungiCanzone(Canzone canzone) {
        brani.add(canzone);
    }

    public void rimuoviCanzone(String titolo) {
        Iterator<Canzone> iterator = brani.iterator();
        while (iterator.hasNext()) {
            Canzone canzone = iterator.next();
            if (canzone.getTitolo().equals(titolo)) {
                iterator.remove();
            }
        }
    }

    public void stampaPlaylist() {
        for (Canzone canzone : brani) {
            System.out.println(canzone.toString());
        }
    }

    public void calcolaDurataTotale() {
        int duratafinale = 0;
        for (Canzone canzone : brani) {
            duratafinale += canzone.getDurata();
        }
        System.out.println("la durata totale della playlist è: " + duratafinale);
    }
}

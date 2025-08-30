
import ex3.Canzone;
import ex3.Playlist;


public class App {
    public static void main(String[] args) throws Exception {
        
        // ex1
        /*
        try {
        
            Prodotto prodotto1 = new Prodotto("carne");
            Prodotto prodotto2 = new Prodotto("pesce");
            Prodotto prodotto3 = new Prodotto("frutta");
            Prodotto prodotto4 = new Prodotto("verdura");
        
            System.out.println("numero prodotti creati è: " + Prodotto.getNumeroProdottiCreati());
        
            prodotto1.infoProdotto();
            prodotto2.infoProdotto();
            prodotto3.infoProdotto();
            prodotto4.infoProdotto();
            
        } catch (IllegalArgumentException e) {
        
            System.out.println(e.getMessage());
            
        }
        */

        // ex2
        /*
        List<Animale> animali = new ArrayList<>();
        animali.add(new Leone("leone1"));
        animali.add(new Serpente("serpente1"));
        animali.add(new Elefante("elefante1"));
        animali.add(new Serpente("serpente2"));
        animali.add(new Leone("leone2"));
        
        for (Animale animale : animali) {
            animale.emettiVerso();
        }
        */

        // ex3
        Playlist playlist1 = new Playlist();
        playlist1.aggiungiCanzone(new Canzone("ciao", 20));
        playlist1.aggiungiCanzone(new Canzone("addio", 40));
        playlist1.aggiungiCanzone(new Canzone("benvenuto", 60));
        playlist1.aggiungiCanzone(new Canzone("buongiorno", 80));
        playlist1.aggiungiCanzone(new Canzone("arrivederci", 80));

        playlist1.stampaPlaylist();
        System.out.println("-----");

        playlist1.rimuoviCanzone("buongiorno");

        playlist1.stampaPlaylist();
        System.out.println("-----");

        playlist1.calcolaDurataTotale();
            
            
    }
}

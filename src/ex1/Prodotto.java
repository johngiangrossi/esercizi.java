package ex1;

/*
Crea una classe Prodotto con i seguenti attributi:
nome (String, private)
codiceProdotto (int, private)
contatoreProdotti (int, private e static)
L'attributo contatoreProdotti deve tenere traccia di quanti oggetti Prodotto sono stati creati. 
Nel costruttore della classe Prodotto, incrementa contatoreProdotti di 1 e assegna il suo nuovo valore a codiceProdotto. 
In questo modo, ogni prodotto avrà un codice univoco e progressivo (1, 2, 3...).
Aggiungi un metodo pubblico e statico getNumeroProdottiCreati() che restituisca il valore di contatoreProdotti. 
Aggiungi un metodo infoProdotto() che stampi nome e codice del prodotto.
Nel Main, crea tre o quattro istanze di Prodotto. 
Dopo averle create, chiama il metodo statico Prodotto.getNumeroProdottiCreati() per verificare che il conteggio sia corretto. 
Infine, chiama infoProdotto() su ciascun oggetto per vedere i loro codici univoci.
*/

public class Prodotto {

    // fields
    private String nome;
    private int codiceProdotto;
    private static int contatoreProdotti;
    
    // costruttore
    public Prodotto(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("hai inserito valori errati");
        }
        this.nome = nome;
        contatoreProdotti++;
        this.codiceProdotto = contatoreProdotti;
    }
    
    // getters
    public String getNome() {
        return nome;
    }
    
    public int getCodiceProdotto() {
        return codiceProdotto;
    }
    
    public static int getContatoreProdotti() {
        return contatoreProdotti;
    }
    
    // setters
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("hai inserito valori errati");
        }
        this.nome = nome;
    }
    
    // metodi
    public static int getNumeroProdottiCreati(){
        return contatoreProdotti;
    }

    public void infoProdotto(){
        System.out.println("il nome del prodotto è: " + getNome() + " , il codice prodotto è: " + getCodiceProdotto());
    } 

}

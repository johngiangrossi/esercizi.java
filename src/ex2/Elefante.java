package ex2;

public class Elefante extends  Animale{

    public Elefante(String nome) {
        super(nome);
    }

    @Override
    public void emettiVerso() {
        System.out.println("animale: " + getNome() + " fa il verso: Barrisce!");
    }

}

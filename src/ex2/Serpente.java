package ex2;

public class Serpente extends Animale {

    public Serpente(String nome) {
        super(nome);
    }

    @Override
    public void emettiVerso() {
        System.out.println("animale: " + getNome() + " fa il verso: Sssss!");
    }

}

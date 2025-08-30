package ex2;

public class Leone extends Animale {

    public Leone(String nome) {
        super(nome);
    }

    @Override
    public void emettiVerso() {
        System.out.println("animale: " + getNome() + " fa il verso: Roar!");
    }

}

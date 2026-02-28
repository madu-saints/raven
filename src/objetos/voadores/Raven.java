package objetos.voadores;

public class Raven implements Voador {
    private String nome;

    public Raven(String nome) {
        this.nome = nome;
    }

    public void falar() {
        System.out.println(nome + " diz: Nunca mais!");
    }

    @Override
    public double voar() {
        System.out.println("Corvo " + nome + " batendo as asas negras.");
        return 0;
    }

    @Override
    public void planar() {
        System.out.println("Corvo planando silenciosamente.");
    }

    @Override
    public boolean pousar() {
        System.out.println("Corvo pousou.");
        return true;
    }

    @Override
    public String toString() {
        return "Corvo: " + nome;
    }
}

package objetos.voadores;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        List<Voador> voadores = new ArrayList<>();
        Random gerador = new Random();

        for (int i = 0; i < 10; i++) {
            int escolha = gerador.nextInt(3);

            if (escolha == 0) {
                voadores.add(new GalinhaVoadora());
            } else if (escolha == 1) {
                voadores.add(new Drone("modelo"));
            } else {
                voadores.add(new Raven("Edgar Allan Poe"));
            }
        }

        System.out.println("--- Revoada ---");

        for (Voador v : voadores) {
            v.voar();   // chamada polimorfica
            v.planar(); // chamada polimorfica
            v.pousar(); // chamada polimorfica

        }
    }
}

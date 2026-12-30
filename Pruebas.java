package poker;

import java.util.Scanner;

public class Pruebas {
    public static void main(String[] args) {
        Mesa mesa = new Mesa();
        Jugador yo = new Jugador("Tito");
        mesa.agregarJugador(yo);

        Blackjack juego21 = new Blackjack(mesa);
        juego21.jugar();
    }
}

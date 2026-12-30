package poker;

import java.util.ArrayList;

public class Mano {

    private ArrayList<Carta> cartas;
    private int apuesta;


    public Mano() {
        this.cartas = new ArrayList<>();
        this.apuesta=0;
    }


    public Mano(ArrayList<Carta> cartas){
        this.cartas = cartas;
        this.apuesta = apuestaInicial;
    }

    public void agregarCartaArriba(Carta carta) {
        carta.voltearCarta();
        cartas.add(carta);
    }

    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }    

    /*
    al final de cada partida se usa, se que lo mas "correcto" seria que las cartas se regresaran a una lista nueva 
    para no destruir objetos ya generados y en una nueva ronda no se generen de nuevo 
    pero estoy en primer semestre tengo derecho a programar mal xd 
    ademas en este caso creo que limpiar algo 
    */
    public void descartarMano() {
        cartas.clear();
    }

    // no se porque puse este metodo, estaba muy inspirado en la madrugada, creo ... 
    // ya recorde porque lo puse xd para el crupier, usare mano en jugador y en crupier para asi el crupier pueda mostrar las cartas en mesa a todos
    // igual funcionara en 21 que las cartas son publicas para todos 
    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    @Override
    public String toString() {
        return cartas.toString();
    }
}

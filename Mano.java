package poker;

import java.util.ArrayList;

public class Mano {

    private ArrayList<Carta> cartas;

    public Mano() {
        this.cartas = new ArrayList<>();
    }


    public Mano(ArrayList<Carta> cartas){
        this.cartas = cartas;
    }

    public void agregarCartaBlackjack(Carta carta) {
        carta.voltearCarta();
        cartas.add(carta);
    }

    /*
    al final de cada partida se usa, se que lo mas "correcto" seria que las cartas se regresaran a una lista nueva 
    para no destruir objetos ya generados y en una nueva ronda no se generen de nuevo 
    pero meee, estoy en primer semestre tengo derecho a programar mal xd 
    ademas en este caso creo que limpiar algo 
    */
    public void limpiar() {
        cartas.clear();
    }

    // no se porque puse este metodo, estaba muy inspirado en la madrugada, creo ... 
    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    @Override
    public String toString() {
        return cartas.toString();
    }
}

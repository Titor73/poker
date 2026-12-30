package poker;

import java.util.ArrayList;

public class Mano {

    private ArrayList<Carta> cartas;
    private int apuesta;


    public Mano() {
        this.cartas = new ArrayList<>();
        this.apuesta=0;
    }


    public Mano(int apuestaInicial){
        this.cartas = new ArrayList<>();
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
        apuesta = 0;
    }

    //=========  BLACKJACK  =========

    public int calcularPuntajeBlackjack() {
        int total = 0;
        int ases = 0;

        for (Carta c : cartas) {
            total += c.getValor().getValorBlackJack();
            if (c.getValor() == Carta.Valor.AS) {
                ases++;
            }
        }
        while (total > 21 && ases > 0) {
            total -= 10;
            ases--;
        }
        return total;
    }

    public boolean tieneBlackjack() {
        return cartas.size() == 2 && calcularPuntajeBlackjack() == 21;
    }

    public boolean estaPasada() {
        return calcularPuntajeBlackjack() > 21;
    }
    
    public boolean sePuedePartir() {
        return cartas.size() == 2 && cartas.get(0).getValor().equals(cartas.get(1).getValor());
    }

    //===================================

    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    public int getApuesta() {
        return apuesta;
    }

    public void setApuesta(int apuesta) {
        this.apuesta = apuesta;
    }

    public void agregarApuesta(int apuesta) {
        this.apuesta += apuesta;
    }

    @Override
    public String toString() {
        return " Apuesta $ " + apuesta + "\n" + cartas.toString();
    }
}

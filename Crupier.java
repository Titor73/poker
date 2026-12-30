package poker;

public class Crupier {
    
    // el crupier crea el mazo, entonces no necesita que le asignen un mazo, lo mismo a la mano, el crupier la crea entonces no necesitan le asignen una m
    private Mazo mazo;
    private Mano mano;

    public Crupier (){
        this.mazo = new Mazo();
        this.mano = new Mano();
    }

    public void manoBlackjack (Jugador jugador){
        jugador.recibirCartaBlackjack(mazo.nextCard());
        jugador.recibirCartaBlackjack(mazo.nextCard());
    }

    public void manoPoker (Jugador jugador) {
        jugador.recibirCartaPoker(mazo.nextCard());
        jugador.recibirCartaPoker(mazo.nextCard());
    }

    public void darCartaBlackjack (Jugador jugador){
        jugador.recibirCartaBlackjack(mazo.nextCard());
    }
    
    //unico para crupier

    public void manoCrupierPoker () {
        mano.agregarCarta(mazo.nextCard());
        mano.agregarCarta(mazo.nextCard());
        mano.agregarCarta(mazo.nextCard());
        mano.agregarCarta(mazo.nextCard());
        mano.agregarCarta(mazo.nextCard());
    }

    public void manoCrupierBlackjack () {
        mano.agregarCarta(mazo.nextCard());
        mano.agregarCartaArriba(mazo.nextCard());
    }

    public void darCartaBlackjack (){
        mano.agregarCartaArriba(mazo.nextCard());
    }

    public void finalBlackjack (){
        mano.getCartas().get(0).voltearCarta();
        pedirHasta17();
    }

    public void pedirHasta17 () {
        if (mano.calcularPuntajeBlackjack() >= 17) return;
        darCartaBlackjack();
        pedirHasta17();
    }

    //===========================

    public Mazo getMazo() {
        return mazo;
    }

    public Mano getMano() {
        return mano;
    }
    
    @Override
    public String toString() {
        return mano.getCartas().toString();
    }
}

package poker;


public class Jugador {

    private int dinero;
    private String nombre;
    private Mano manoJugador;


    public Jugador(String nombre, Mano manoJugador) {
        this.dinero = 1500;
        this.nombre = nombre;
        this.manoJugador = manoJugador;
    }

    
}
package poker;


public class Jugador {

    private int dinero;
    private int apuesta;
    private String nombre;
    private Mano manoJugador;
    //siento que usar plantado y fold se podrian comprimir en un solo atributo, pero prefiero no arriesgar 
    private boolean plantado;
    private boolean fold;


    public Jugador(String nombre, Mano manoJugador) {
        this.dinero=2500; // todo jugador empieza con 2500
        this.nombre=nombre;
        this.manoJugador=manoJugador;
        this.plantado=false; // para blackjack
        this.fold=false; // para poker
    }

    public void ganarApuesta(int pool) {
        dinero += pool;
    }

    public void recibirCartaBlackjack(Carta carta) {
        manoJugador.agregarCartaBlackjack(carta);
    }

    public void apostar(int apuesta) {
        if (apuesta<0 || apuesta>dinero) {
            System.out.println("Apuesta no valida");
            return;
        }
        dinero -= apuesta;
        this.apuesta = apuesta;
    }
    
    public void Plantarse() {
        plantado = true;
    }

    public void entrarApuesta(){
        plantado = false;
    }

    public  void fold(){
        fold = true;
    }

    public boolean isPlantado(){
        return plantado;
    }

    public boolean isFold(){
        return fold;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " [$" + dinero + "] | Apuesta: $" + apuesta + " | Mano: " + manoJugador;
    }

}
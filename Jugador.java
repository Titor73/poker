package poker;


public class Jugador {

    private int dinero;
    private int apuesta;
    private String nombre;
    private Mano mano1;
    private Mano mano2; //para blackjack si decide partir la mano 
    private boolean fold;
    // creando la mesa me di cuenta que me falto agregar el parametro de asiento al jugador para poder saber cuando se retira
    private int asiento;

    // este constructor lo ocupare? no creo pero se queda xd
    public Jugador(String nombre, Mano manoJugador) {
        this.dinero=2500; // todo jugador empieza con 2500
        this.nombre=nombre;
        this.mano1=manoJugador;
        this.mano2=null;
        this.fold=false; // para poker
    }

    public Jugador(String nombre) {
        this.dinero=2500; // todo jugador empieza con 2500
        this.nombre=nombre;
        mano1=new Mano();
        mano2=null;
        this.fold=false; // para poker
    }

    public void ganarApuesta(int pool) {
        dinero += pool;

    }

    public void recibirCartaBlackjack(Carta carta) {
        mano1.agregarCartaArriba(carta);
    }

    public void recibirCartaPoker(Carta carta) {
        mano1.agregarCarta(carta);
    }

    public void apostar(int apuesta) {
        if (apuesta<0 || apuesta>dinero) {
            System.out.println("Apuesta no valida");
            return;
        }
        dinero -= apuesta;
        this.apuesta = apuesta;
    }


    public void partirMano(){
        if(apuesta > dinero || mano1.getCartas().size() != 2 || !mano1.getCartas().get(0).getValor().equals(mano1.getCartas().get(1).getValor())){
            System.out.println("Esta mano no se puede partir");
            return;
        }
        mano2 = new Mano();
        mano2.agregarCarta(mano1.getCartas().remove(1));
    }
    
    public  void fold(){
        fold = true;
    }

    public boolean isFold(){
        return fold;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAsiento() { 
        return asiento; 
    }

    public void setAsiento(int asiento) {
        this.asiento=asiento;
    }

    @Override
public String toString() {
    String info = nombre + " - [$" + dinero + "] | Apuesta: $" + apuesta + " | Mano 1: " + mano1;
    if (mano2 != null) {
        info += " | Mano 2: " + mano2;
    }
    return info;
}

}



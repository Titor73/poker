package poker;


public class Jugador {

    private int dinero;
    private String nombre;
    private Mano mano1;
    private Mano mano2; // para blackjack si decide partir la mano
    private boolean fold;
    private int asiento;

    public Jugador(String nombre, Mano manoJugador) {
        this.dinero = 2500;
        this.nombre = nombre;
        this.mano1 = manoJugador;
        this.mano2 = null;
        this.fold = false;
    }

    public Jugador(String nombre) {
        this.dinero = 2500;
        this.nombre = nombre;
        this.mano1 = new Mano();
        this.mano2 = null;
        this.fold = false;
    }

    // --- Métodos de dinero y apuestas ---
    public void apostar(int cantidad) {
        if (cantidad <= 0 || cantidad > dinero) {
            System.out.println("Apuesta no valida");
            return;
        }
        dinero -= cantidad;
        mano1.setApuesta(cantidad);
    }

    public void doblarApuesta(Mano mano) {
        int extra = mano.getApuesta();
        if (dinero < extra) {
            System.out.println("No tienes suficiente dinero para doblar");
            return;
        }
        dinero -= extra;
        mano.agregarApuesta(extra);
    }

    public void ganarApuesta(int pool) {
        dinero += pool;
    }

    // Para pagar una mano específica en Blackjack (ej. multiplicador 2 si gana, 1 si empata)
    public void ganarMano(Mano mano, int multiplicador) {
        dinero += mano.getApuesta() * multiplicador;
        mano.setApuesta(0);
    }

    public boolean tieneDinero() {
        return dinero > 0;
    }

    // --- Métodos de cartas y manos ---
    public void recibirCartaBlackjack(Carta carta) {
        mano1.agregarCartaArriba(carta);
    }

    public void recibirCartaPoker(Carta carta) {
        mano1.agregarCarta(carta);
    }

    public void partirMano() {
        if (!mano1.sePuedePartir()) {
            System.out.println("Esta mano no se puede partir");
            return;
        }
        if (dinero < mano1.getApuesta()) {
            System.out.println("No tienes suficiente dinero para partir la mano");
            return;
        }
        dinero -= mano1.getApuesta();
        mano2 = new Mano(mano1.getApuesta());
        mano2.agregarCarta(mano1.getCartas().remove(1));
    }

    public void descartarMano() {
        mano1.descartarMano();
        mano2 = null;
        fold = false;
    }

    // --- Fold (Póker) ---
    public void fold() {
        fold = true;
    }

    public boolean isFold() {
        return fold;
    }

    // --- Getters y Setters ---
    public int getDinero() {
        return dinero;
    }

    public String getNombre() {
        return nombre;
    }

    public Mano getMano1() {
        return mano1;
    }

    public Mano getMano2() {
        return mano2;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setAsiento(int asiento) {
        this.asiento = asiento;
    }

    @Override
    public String toString() {
        String info = nombre + " - Dinero $" + dinero + "\n | Mano 1: " + mano1;
        if (mano2 != null) {
            info += "\n | Mano 2: " + mano2;
        }
        return info;
    }
}



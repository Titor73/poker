package poker;

public class Mesa {

    private Jugador[] jugadores;
    private Crupier crupier; 
    private int pool;//solo valido en poker, en 21 se reparte por la casa

    public Mesa() {
        this.jugadores = new Jugador[10];
        this.crupier = new Crupier();
        this.pool = 0;
    }

    public void agregarJugador(Jugador jugador) {
        if (jugador == null) return;
        for (int i = 0; i < jugadores.length; i++) {
            if (jugadores[i] == null) {
                jugadores[i] = jugador;
                jugador.setAsiento(i);
                return;
            }
        }
        System.out.println("Mesa llena");
    }

    public void sacarJugador(Jugador jugador) {
        jugadores[jugador.getAsiento()]=null;
    }

    public void agregarPool(int cantidad) {
        if (cantidad > 0) {
            this.pool += cantidad;
        }
    }

    public void limpiarMesa () {
        for(Jugador j : jugadores){
            if(j==null) continue;
            j.descartarMano();
        }
        crupier.getMano().descartarMano();
    } 

    // ===========================
    public Jugador[] getJugadores() { 
        return jugadores;
    }

    public Crupier getCrupier(){ 
        return crupier; 
    }

    public int getPool() {
        return pool;
    }


}
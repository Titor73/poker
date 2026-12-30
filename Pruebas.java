package poker;

public class Pruebas {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA 1: Par de OCHOS ===");
        Jugador j1 = new Jugador("Ana");
        j1.apostar(200);
        j1.recibirCartaBlackjack(new Carta(Carta.Valor.OCHO, Carta.Palo.CORAZON));
        j1.recibirCartaBlackjack(new Carta(Carta.Valor.OCHO, Carta.Palo.TREBOL));

        System.out.println("Antes:   " + j1);
        j1.partirMano();
        System.out.println("Después: " + j1);
    }
}

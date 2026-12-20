package poker;

public class Pruebas {
    public static void main(String[] args) {
        Carta c1 = new Carta(Carta.Valor.DOS, Carta.Palo.CORAZON,false);
        System.out.println(c1.toString());
        c1.voltearCarta();
        System.out.println(c1.getPalo().equals(Carta.Palo.CORAZON));

    }
}

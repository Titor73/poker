package poker;

import java.util.ArrayList;

public class Pruebas {
    public static void main(String[] args) {
        Carta c1 = new Carta(Carta.Valor.DOS, Carta.Palo.CORAZON,false);
        System.out.println("1. "+c1.toString());
        c1.voltearCarta();
        System.out.println("1. "+c1.getPalo().equals(Carta.Palo.CORAZON));
        System.out.println("1. "+c1.toString());

        Mazo m1 = new Mazo(new ArrayList<>());

        m1.crearMazoBlackJack();


        Carta c2 = m1.getCartaAleatorio();
        c2.voltearCarta();
        System.out.println("2. "+c2.toString());


    }
}

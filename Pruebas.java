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

        Carta c3 = m1.getCartaAleatorio();
        c3.voltearCarta();
        System.out.println("3. "+c3.toString());

        Carta c4 = m1.getCartaAleatorio();
        c4.voltearCarta();
        System.out.println("4. "+c4.toString());

        Carta [] mano = new Carta[2];
        mano[0]=c3;
        mano[1]=c4;
        System.out.println(mano.toString());


        Mano h1 = new Mano();
        // esto esta bien
        m1.manoBlackjack(h1);
        
        System.out.println(h1.toString());

        
    }
}

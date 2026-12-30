package poker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mazo {
    
    private List <Carta> Mazo;
    private static final Random aleatorio = new Random();

    /*
    los mazos solo tienen 2 propiedades, 
    una lista finita de cartas
    una top card o next cart
    si la lista esta ordenada basta con decirle "top card" a una carta aleatoria por salir
    ese metodo puede ser "nextCard" y asi sea 21 o poker ambos casos utilizaran solamente las reglas base
    asi que bueno, mande casi todo el codigo de aqui a la clase crupier para repartir las cartas
    crupier solo ocupa nextcard para dar cartas como en la vida real, asi esta mas limpio el codigo
    */ 

    public Mazo () {
        Mazo = new ArrayList<>();
    }

    public void mazoBlackJack(){
        Mazo = new ArrayList<>(260);
        for(int i=0; i<5; i++){
            generaMazo52();
        }

    }

    public void mazoPoker(){
        Mazo = new ArrayList<>(52);
        generaMazo52();
    }

    private void generaMazo52(){
        //guardar los palos y valores para crear las cartas
        Carta.Palo[] palos = Carta.Palo.values();
        Carta.Valor[] valores = Carta.Valor.values();
        for (int i = 0; i < palos.length; i++) {
            for (int j = 0; j < valores.length; j++) {
                Carta Carta = new Carta(valores[j], palos[i]);
                Mazo.add(Carta);
            }
        }
    }

    public int cantidadCartas() {
        return this.Mazo.size();
    }
    
    public Carta nextCard (){
        return Mazo.remove(aleatorio.nextInt(Mazo.size()));
    }

}

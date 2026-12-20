package poker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mazo {
    
    // me acompleja empezar esta clase poruqe apartir de aqui ya solo funciono con fe, videos de apuestas y una vision muy vaga del programa 
    // el mazo no es final, el mazo constantemente va a estar cambiando 

    private List <Carta> mazo; // = new ArrayList<>(260);

    /*
    el constructor es muy simple, me hace preguntar si en verdad necesito este objeto?
    aunque pensando bien en todo lo que hara el mazo tal vez si me conviene que este como un objeto 
    el crupier si bien administra el mazo, el mazo puede tener propiedades que simplifiquen al crupier 
    */
    public Mazo (List<Carta> mazo) {
        this.mazo=mazo;
    }

    public List <Carta> crearMazoBlackJack(){
        mazo = new ArrayList<>(260);
        for(int i=0; i<5; i++){
            generaMazo52(mazo);
        }
        return mazo;
    }

    private void generaMazo52(List<Carta> mazo){

        //guardar los palos y valores para crear las cartas
        Carta.Palo[] palos = Carta.Palo.values();
        Carta.Valor[] valores = Carta.Valor.values();

        // recorre los palos 
        for (int i = 0; i < palos.length; i++) {
            Carta.Palo paloActual = palos[i];
            //recorre los valores 
            for (int j = 0; j < valores.length; j++) {
                Carta.Valor valorActual = valores[j];
                Carta Carta = new Carta(valorActual, paloActual);
                mazo.add(Carta);
            }
        }
    }

    public Carta getCartaAleatorio (){
        return mazo.remove(new Random().nextInt(mazo.size()));
    }

}

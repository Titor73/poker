package poker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mazo {
    
    // me acompleja empezar esta clase poruqe apartir de aqui ya solo funciono con fe, videos de apuestas y una vision muy vaga del programa 
    // el mazo no es final, el mazo constantemente va a estar cambiando 

    // para evitar problemas a futuro nombrare "mazo" por "listaMazo" para diferenciarlo mas facilmente del ojeto "Mazo"
    private List <Carta> listaMazo; // = new ArrayList<>(260);


    /*
    el constructor es muy simple, me hace preguntar si en verdad necesito este objeto?
    aunque pensando bien en todo lo que hara el mazo tal vez si me conviene que este como un objeto 
    el crupier si bien administra el mazo, el mazo puede tener propiedades que simplifiquen al crupier 
    */
    public Mazo (List<Carta> listaMazo) {
        this.listaMazo=listaMazo;
    }

    public List <Carta> crearMazoBlackJack(){
        listaMazo = new ArrayList<>(260);
        for(int i=0; i<5; i++){
            generaMazo52(listaMazo);
        }
        return listaMazo;
    }

    public List <Carta> crearMazoPoker(){
        listaMazo = new ArrayList<>(52);
        generaMazo52(listaMazo);
        return listaMazo;
    }

    private void generaMazo52(List<Carta> listaMazo){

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
                listaMazo.add(Carta);
            }
        }
    }

    public Carta getCartaAleatorio (){
        return listaMazo.remove(new Random().nextInt(listaMazo.size()));
    }

    //esto igual deberia hacerlo el crupier o el jugador pero por el momento las pruebas van bien 


    // este constructor talvez no se use, seria mejor simplemente que valide si el juego es poker o black jack y asi no de mas cartas si es poker o pasa de 21
    public void manoPoker (Carta [] manoPoker){
        manoPoker[0]=getCartaAleatorio();
        manoPoker[1]=getCartaAleatorio();
    }

    public void manoBlackjack (Mano manoJugador){
        manoJugador.agregarCartaBlackjack(getCartaAleatorio());
        manoJugador.agregarCartaBlackjack(getCartaAleatorio());
    }

}

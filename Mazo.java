package poker;

import java.util.ArrayList;
import java.util.List;

public class Mazo {
    
    // me acompleja empezar esta clase poruqe apartir de aqui ya solo funciono con fe, videos de apuestas y una vision muy vaga del programa 
    // el mazo no es final, el mazo constantemente va a estar cambiando 

    private List <Carta> mazo; // = new ArrayList<>(260);

    /*
    el constructor es muy simple, me hace preguntar si en verdad necesito este objeto?
    aunque pensando bien en todo lo que hara el mazo tal vez si me conviene que este como un objeto 
    el crupier si bien administra el mazo, el mazo puede tener propiedades que simplifiquen al crupier 
    */
    public Mazo () {
        this.mazo=mazo;
    }

    public Mazo crearMazoBlackJack(){
        mazo = new ArrayList<>(260);
        for(int i=0; i<5; i++){
            
        }
        return mazo;
    }

}

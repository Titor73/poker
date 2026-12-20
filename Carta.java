package poker;

    public class Carta {
    // se hace final porque la carta nunca va a cambiar, un As de corazon siempre sera un As de corazon
    private final Palo palo;
    private final Valor valor;
    private boolean visible;

    // constructor usado en todas las cartas
    public Carta(Valor valor, Palo palo, boolean visible) {
        this.palo=palo;
        this.valor=valor;
        this.visible=visible;
    }

    //este constructor se usara en 21 y en texana con las cartas visibles
    /*
    realmente necesito 2 constructores??? 
    todas las cartas se crearan y meteran en un mazo, el mazo las repartira y en juego la carta sera visible o invisible
    por el momento dejare los 2 constructores pero creo que no sera necesario un segundo constructor, al menos que el mazo cree cartas 
    cambio el visible por false, sera mejor el false asi el constructor que se use al crear el mazo es el corto
    */
    public Carta(Valor valor, Palo palo) {
        this.palo = palo;
        this.valor = valor;
        this.visible = false;
    }

    /*
    no conocia los metodos enum, pero estan muy potentes O.O te permite crear codigo dentro del mismo metodo 
    constructores, objetos y todo para restringir valores especificos, que maravilla 
    */
    public enum Palo {
        CORAZON("♥", "ROJO"),
        DIAMANTE("♦", "ROJO"),
        PICA("♠", "NEGRO"),
        TREBOL("♣", "NEGRO");

        private final String simboloPalo;
        private final String color;

        Palo(String simboloPalo, String color) {
            this.simboloPalo=simboloPalo;
            this.color=color;
        }

        public String getColor() {
            return color;
        }

        public String getSimboloPalo() {
            return simboloPalo;
        }
    }
    
    // se agrega un espacio porque en las pruebas el 10 tenia un tama;o diferente
    // se agrega el valor de blackjack, se confia en el yo del futuro para que resuelva el tema del As en eljuego
    public enum Valor {
        DOS("2 ", 2, 2),
        TRES("3 ", 3, 3),
        CUATRO("4 ", 4, 4),
        CINCO("5 ", 5, 5),
        SEIS("6 ", 6, 6),
        SIETE("7 ", 7, 6),
        OCHO("8 ", 8, 8),
        NUEVE("9 ", 9, 9),
        DIEZ("10", 10, 10),
        J("J ", 11, 10),
        Q("Q ", 12, 10),
        K("K ", 13, 10),
        AS("As", 14, 11);

        private final String simboloCarta;
        private final int prioridadTexana;
        private final int valorBlackJack;
        
        Valor(String simboloCarta, int prioridadTexana, int valorBlackJack) {
            this.simboloCarta=simboloCarta;
            this.prioridadTexana=prioridadTexana;
            this.valorBlackJack=valorBlackJack;
        }

        public String getSimboloCarta() {
            return simboloCarta;
        }

        public int getPrioridadTexana() {
            return prioridadTexana;
        }
        
        public int getValorBlackJack() {
            return valorBlackJack;
        }
    }

    public Palo getPalo() {
        return palo;
    }

    public Valor getValor() {
        return valor;
    }

    public String getSimboloCarta() {
        return valor.getSimboloCarta();
    }

    public String getColor() {
        return palo.getColor();
    }

    public int getPrioridadTexana() {
        return valor.getPrioridadTexana(); 
    }

    public String getSimboloPalo() {
        return palo.getSimboloPalo();
    }

    public boolean isVisible() {
        return visible;
    }

    public void voltearCarta() {
        this.visible=!visible;
    }

    // estos 2 los dejo por si las dudas no creo que se ocupe 
    public void cartaArriba() {
        this.visible=true;
    }

    public void cartaAbajo() {
        this.visible=false;
    }

    //no se implementa el metodo set porque las cartas no cambian su valor por lo mismo se implementan variables final 

    @Override
    public String toString() {
        return isVisible() ? "| " + getSimboloCarta() + getSimboloPalo() + " |" : "| X ? |";
    }
}
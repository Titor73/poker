package poker;

import java.util.Scanner;

public class Blackjack {
    private Mesa mesa;
    private Scanner entrada;
    private boolean partidaTerminada;

    public Blackjack(Mesa mesa) {
        this.mesa = mesa;
        this.entrada = new Scanner(System.in);
        this.partidaTerminada = false;
        if (mesa.getCrupier().getMazo().cantidadCartas() < 60) {
            mesa.getCrupier().getMazo().mazoBlackJack();
        }
    }

    public void jugar() {
        while (!partidaTerminada) {
            jugarRonda();

            System.out.print("\n¿Jugar otra ronda de Blackjack? (s/n): ");
            String respuesta = entrada.nextLine().trim().toLowerCase();
            if (respuesta.equals("n")) {
                partidaTerminada = true;
            }
        }
    }

    private void jugarRonda() {
        Crupier crupier = mesa.getCrupier();

        // 1. Verificar si hay menos de 60 cartas para rehacer el mazo de 260
        if (crupier.getMazo().cantidadCartas() < 60) {
            crupier.getMazo().mazoBlackJack();
            System.out.println("Quedaban menos de 60 cartas. El crupier preparó un nuevo mazo de 260 cartas.");
        }

        // 2. Limpiar manos de la ronda anterior (jugadores + crupier)
        mesa.limpiarMesa();
        crupier.getMano().descartarMano();

        // 3. Flujo de la ronda
        faseApuestas();
        repartoInicial();
        mostrarMesa();
        turnoJugadores();
        turnoCrupier();
        resolverRonda();
    }

    private void faseApuestas() {
        System.out.println("\n=== FASE DE APUESTAS ===");
        for (Jugador j : mesa.getJugadores()) {
            if (j != null && j.tieneDinero()) {
                System.out.print(j.getNombre() + " (Dinero: $" + j.getDinero() + "), ingresa tu apuesta: ");
                int monto = Integer.parseInt(entrada.nextLine());
                j.apostar(monto);
            }
        }
    }

    private void repartoInicial() {
        Crupier crupier = mesa.getCrupier();
        for (Jugador j : mesa.getJugadores()) {
            if (j != null && j.getMano1().getApuesta() > 0) {
                crupier.manoBlackjack(j);
            }
        }
        crupier.manoCrupierBlackjack();
    }

    private void mostrarMesa() {
        System.out.println("\n--- ESTADO DE LA MESA ---");
        System.out.println("Crupier: " + mesa.getCrupier().getMano().getCartas());
        for (Jugador j : mesa.getJugadores()) {
            if (j != null && j.getMano1().getApuesta() > 0) {
                System.out.println(j);
            }
        }
    }

    private void turnoJugadores() {
        System.out.println("\n=== TURNO DE LOS JUGADORES ===");
        for (Jugador j : mesa.getJugadores()) {
            if (j == null || j.getMano1().getApuesta() == 0) continue;

            jugarMano(j, j.getMano1(), "Mano 1", true);

            // Si el jugador partió su mano, ahora juega Mano 2
            if (j.getMano2() != null) {
                jugarMano(j, j.getMano2(), "Mano 2", false);
            }
        }
    }

    private void jugarMano(Jugador j, Mano mano, String etiqueta, boolean puedePartir) {
        Crupier crupier = mesa.getCrupier();
        boolean plantado = false;

        while (!plantado && !mano.estaPasada()) {
            System.out.println("\nTurno de " + j.getNombre() + " - " + etiqueta);
            System.out.println("Cartas: " + mano.getCartas() + " (Puntaje: " + mano.calcularPuntajeBlackjack() + ")");
            System.out.println("Crupier muestra: " + crupier.getMano().getCartas());

            if (mano.tieneBlackjack()) {
                System.out.println("¡Blackjack!");
                break;
            }

            System.out.print("1) Pedir  2) Plantarse  3) Doblar");
            if (puedePartir && mano.sePuedePartir()) {
                System.out.print("  4) Partir mano");
            }
            System.out.print("\nOpción: ");
            String op = entrada.nextLine().trim();

            switch (op) {
                case "1":
                    mano.agregarCartaArriba(crupier.getMazo().nextCard());
                    if (mano.estaPasada()) {
                        System.out.println("Cartas: " + mano.getCartas() + " (Puntaje: " + mano.calcularPuntajeBlackjack() + ")");
                        System.out.println("¡Te pasaste de 21!");
                    }
                    break;
                case "2":
                    plantado = true;
                    break;
                case "3":
                    if (j.getDinero() >= mano.getApuesta()) {
                        j.doblarApuesta(mano);
                        mano.agregarCartaArriba(crupier.getMazo().nextCard());
                        System.out.println("Doblaste. Cartas: " + mano.getCartas() + " (Puntaje: " + mano.calcularPuntajeBlackjack() + ")");
                        plantado = true;
                    } else {
                        System.out.println("No tienes suficiente dinero para doblar.");
                    }
                    break;
                case "4":
                    if (puedePartir && mano.sePuedePartir()) {
                        j.partirMano();
                        if (j.getMano2() != null) {
                            j.getMano1().agregarCartaArriba(crupier.getMazo().nextCard());
                            j.getMano2().agregarCartaArriba(crupier.getMazo().nextCard());
                            puedePartir = false;
                            System.out.println("Mano partida en dos.");
                        }
                    } else {
                        System.out.println("Opción no válida.");
                    }
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private void turnoCrupier() {
        System.out.println("\n=== TURNO DEL CRUPIER ===");
        Crupier crupier = mesa.getCrupier();
        crupier.finalBlackjack();
        System.out.println("Crupier final: " + crupier.getMano().getCartas()
                + " (Puntaje: " + crupier.getMano().calcularPuntajeBlackjack() + ")");
    }

    private void resolverRonda() {
        System.out.println("\n=== RESULTADOS ===");
        int puntajeCrupier = mesa.getCrupier().getMano().calcularPuntajeBlackjack();
        boolean crupierPasado = mesa.getCrupier().getMano().estaPasada();

        for (Jugador j : mesa.getJugadores()) {
            if (j == null) continue;

            evaluarMano(j, j.getMano1(), "Mano 1", puntajeCrupier, crupierPasado);
            if (j.getMano2() != null) {
                evaluarMano(j, j.getMano2(), "Mano 2", puntajeCrupier, crupierPasado);
            }
            System.out.println(j.getNombre() + " ahora tiene $" + j.getDinero());
        }
    }

    private void evaluarMano(Jugador j, Mano mano, String etiqueta, int puntajeCrupier, boolean crupierPasado) {
        if (mano.getApuesta() == 0) return;

        int puntajeJugador = mano.calcularPuntajeBlackjack();

        if (mano.estaPasada()) {
            System.out.println(j.getNombre() + " (" + etiqueta + "): Se pasó de 21. Pierde $" + mano.getApuesta());
            mano.setApuesta(0);
        } else if (crupierPasado || puntajeJugador > puntajeCrupier) {
            System.out.println(j.getNombre() + " (" + etiqueta + "): ¡Gana!");
            j.ganarMano(mano, 2);
        } else if (puntajeJugador == puntajeCrupier) {
            System.out.println(j.getNombre() + " (" + etiqueta + "): Empate (Push).");
            j.ganarMano(mano, 1);
        } else {
            System.out.println(j.getNombre() + " (" + etiqueta + "): Pierde $" + mano.getApuesta());
            mano.setApuesta(0);
        }
    }
}
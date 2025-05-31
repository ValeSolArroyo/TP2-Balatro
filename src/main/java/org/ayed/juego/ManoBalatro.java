package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class ManoBalatro {
    private Carta[] cartas;
    private Joker[] jokers;
    private int cantCartas;
    private int cantJokers;

    /**
     * Constructor ManoBalatro.
     */
    public ManoBalatro() {
        cartas = new Carta[5];
        jokers = new Joker[5];
        cantCartas = 0;
        cantJokers = 0;
    }

    /**
     * Agrega una carta al mazo
     * 
     * @param carta Carta a agregar
     */
    public void agregarCarta(Carta carta) {
        if (cantCartas < 5) {
            cartas[cantCartas++] = carta;
        }
    }

    /**
     * Agrega un joker al mazo
     * 
     * @param joker Joker a agregar
     */
    public void agregarJoker(Joker joker) {
        if (cantJokers < 5) {
            jokers[cantJokers++] = joker;
        }
    }

    /**
     * Calcula el puntaje del jugador
     * 
     * @return El puntaje como (suma de cartas) * (suma de jokers)
     */
    public NumeroGrande calcularPuntaje() {
        NumeroGrande sumaCartas = new NumeroGrande("0");
        for (int i = 0; i < cantCartas; i++) {
            sumaCartas = sumaCartas.sumar(new NumeroGrande(String.valueOf(cartas[i].getValor())));
        }

        NumeroGrande sumaJokers = new NumeroGrande("0");
        for (int i = 0; i < cantJokers; i++) {
            sumaJokers = sumaJokers.sumar(new NumeroGrande(String.valueOf(jokers[i].getValor())));
        }

        return sumaCartas.multiplicar(sumaJokers);
    }

    /**
     * Obtiene las cartas
     * 
     * @return Las cartas del jugador
     */
    public Carta[] getCartas() {
        return cartas;
    }

    /**
     * Obtiene los jokers
     * 
     * @return Las jokers del jugador
     */
    public Joker[] getJokers() {
        return jokers;
    }

    /**
     * Obtiene la cantidad de cartas que tiene el jugador
     * 
     * @return La cantidad de cartas
     */
    public int getCantCartas() {
        return cantCartas;
    }

    /**
     * Obtiene la cantidad de jokers que tiene el jugador
     * 
     * @return La cantidad de jokers
     */
    public int getCantJokers() {
        return cantJokers;
    }
}

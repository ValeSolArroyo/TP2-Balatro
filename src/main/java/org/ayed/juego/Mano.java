package org.ayed.juego;

public class Mano {
    private Carta[] cartas = new Carta[5];
    private int cantidadCartas = 0;
    private int cantidadJokers = 0;

    /**
     * Agrega carta a la mano.
     * 
     * @param carta Carta que se va a agregar.
     */
    public void agregarCarta(Carta carta) {
        if (cantidadCartas < 5) {
            cartas[cantidadCartas++] = carta;
        } else {
            System.out.println("Ya hay 5 cartas en la mano.");
        }
    }

    /**
     * Agrega Joker a la mano.
     * 
     * @param joker Joker a agregar.
     */
    public void agregarJoker(Joker joker) {
        if (cantidadJokers < 5) {
            jokers[cantidadJokers++] = joker;
        } else {
            System.out.println("Ya hay 5 Jokers en juego.");
        }
    }

    /**
     * Quita Joker de la mano.
     */
    public void quitarJoker() {
        if (cantidadJokers > 0) {
            cantidadJokers--;
            jokers[cantidadJokers] = null;
        } else {
            System.out.println("No hay Jokers para quitar.");
        }
    }

    /**
     * Suma el valor de las cartas en la mano.
     * 
     * @return el total del puntaje de las cartas.
     */
    public int calcularValorCartas() {
        int suma = 0;
        for (int i = 0; i < cantidadCartas; i++) {
            suma += cartas[i].obtenerPuntajeCarta();
        }
        return suma;
    }

    /**
     * Suma el valor de los Joker.
     * 
     * @return el total del puntaje de los Jokers.
     */
    public int calcularValorJokers() {
        int suma = 0;
        for (int i = 0; i < cantidadJokers; i++) {
            suma += jokers[i].obtenerPuntajeJoker();
        }
        return suma;
    }

    /**
     * Calcula el puntaje total de la mano.
     * 
     * @return el puntaje total.
     */
    public int calcularPuntajeTotal() {
        int valorCartas = calcularValorCartas();
        int valorJokers = calcularValorJokers();
        return valorCartas * (valorJokers > 0 ? valorJokers : 1);
    }

    /**
     *Muestra el puntaje obtenido. 
     */
    public void mostrarPuntaje() {
        int puntaje = calcularPuntajeTotal();
        System.out.println("Puntaje total de la mano: " + puntaje);
    }
    
    /**
     * Devuelve la cantidad de cartas en la mano.
     * 
     * @return la cantidad de cartas.
     */
    public int cantidadCartas() {
        return cantidadCartas;
    }

    /**
     * Devuelve la cantidad de Jokers en la mano.
     * 
     * @return la cantidad de Jokers.
     */
    public int cantidadJokers() {
        return cantidadJokers;
    }


}

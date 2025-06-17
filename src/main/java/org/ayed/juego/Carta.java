package org.ayed.juego;

import java.util.Objects;

public class Carta {
    private static final char CORAZON = '♥';
    private static final char DIAMANTE = '♦';
    private static final char TREBOL = '♣';
    private static final char PICA = '♠';

    private int puntaje;
    private int numero;
    private char palo;

    /**
     * Crea una carta con número y palo específicos.
     * 
     * @param numero 	Número de la carta (2 a 14).
     * @param palo 		Palo de la carta ('♥', '♦', '♣', '♠').
     * @throws IllegalArgumentException si la carta no es válida.
     */
    public Carta(int numero, char palo) {
        boolean valida = cartaValida(numero, palo);
        if (!valida) {
            throw new IllegalArgumentException("La carta no es valida");
        }

        this.palo = palo;
        this.numero = numero;
        this.puntaje = puntaje(numero, palo);
    }

    /**
     * Verifica si la carta con número y palo es válida.
     * 
     * @param numero 	Número de la carta.
     * @param palo 		Palo de la carta.
     * @return true si la carta es válida, false si no lo es.
     */
    private boolean cartaValida(int numero, char palo) {
        boolean numeroValido = numero >= 2 && numero <= 14;
        boolean paloValido = palo == CORAZON || palo == DIAMANTE || palo == TREBOL || palo == PICA;
        return numeroValido && paloValido;
    }

    /**
     * Verifica si otra carta tiene el mismo número y palo.
     * 
     * @param carta 	Carta a comparar.
     * @return true si ambas cartas son iguales, false de lo contrario.
     */
    public boolean mismaCarta(Carta carta) {
        return palo == carta.palo() && numero == carta.numero();
    }

    /**
     * Calcula el puntaje de la carta según su número.
     * 
     * @param numero 	Número de la carta.
     * @param palo 		Palo de la carta.
     * @return Puntaje asignado a la carta.
     */
    private int puntaje(int numero, char palo) {
        if (numero <= 14 && numero > 10) {
            return 10;
        } else {
            return numero;
        }
    }

    /**
     * Obtiene el puntaje de la carta.
     * 
     * @return Puntaje de la carta.
     */
    public int puntaje() {
        return puntaje;
    }

    /**
     * Obtiene el palo de la carta.
     * 
     * @return Palo de la carta.
     */
    public char palo() {
        return palo;
    }

    /**
     * Obtiene el número de la carta.
     * 
     * @return Número de la carta.
     */
    public int numero() {
        return numero;
    }

    /**
     * Calcula la sinergia entre esta carta y otra carta, considerando su número, palo, puntaje y un valor aleatorio adicional.
     * 
     * @param cartaB 			Carta con la que calcular la sinergia.
     * @param numeroAleatorio 	Número aleatorio a sumar como factor adicional de sinergia.
     * @return Puntaje de la sinergía entre dos cartas.
     */
    public int sinergia(Carta cartaB, int numeroAleatorio) {
        int sinergia = 0;

        if (palo() == cartaB.palo()) {
            sinergia += 5;
        }

        if (numero() == cartaB.numero()) {
            sinergia += 15;
        }

        int distancia = 12 - Math.abs(puntaje() - cartaB.puntaje());
        sinergia += distancia;

        sinergia += numeroAleatorio;

        return sinergia;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero, palo);
    }

    @Override
    public String toString() {
        return numero + " " + palo;
    }
}
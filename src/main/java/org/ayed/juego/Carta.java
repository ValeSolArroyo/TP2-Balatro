package org.ayed.juego;

public class Carta {
    private int valor;

    /**
     * Constructor de carta.
     * 
     * @param valor Valor de la carta.
     */
    public Carta(int valor) {
        this.valor = valor;
    }

    /**
     * Obtiene el valor de la carta.
     * 
     * @return el valor de la carta.
     */
    public int obtenerCarta() {
        return valor;
    }

    /**
     * Cambia el valor de la carta.
     * 
     * @param valor nuevo valor de la carta.
     */
    public void cambiarCarta(int valor) {
        this.valor = valor;
    }

    /**
     * Muestra el valor de la carta en consola.
     */
    public void mostrarCarta() {
        System.out.println("Carta con valor: " + valor);
    }

    /**
     * Representación en String de la carta.
     * 
     * @return una cadena que representa el valor de la carta.
     */
    public String cadenaDeCarta() {
        return "Carta con valor: " + valor;
    }
    
    /**
     * Devuelve el puntaje que tiene cada carta.
     * 
     * @param valor Valor de la carta.
     * @return el puntaje de cada carta.
     */
    public int obtenerPuntajeCarta() {
        switch (valor) {
            case 1:  // As
                return 35;
            case 11: // Jota
                return 22;
            case 12: // Reina
                return 24;
            case 13: // Rey
                return 26;
            default: // 2 al 10
                return valor * 2;
        }
    }
}
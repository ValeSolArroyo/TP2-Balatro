package org.ayed.juego;

public class Joker {
    private int valor;

    /**
     * Constructor del Joker.
     * 
     * @param valor Valor del Joker.
     */
    public Joker(int valor) {
        this.valor = valor;
    }

    /**
     * Obtiene el valor del Joker.
     * 
     * @return valor del Joker.
     */
    public int obtenerValor() {
        return valor;
    }

    /**
     * Cambia el valor del Joker.
     * 
     * @param nuevoValor nuevo valor a asignar.
     */
    public void cambiarValor(int valor) {
        this.valor = valor;
    }

    /**
     * Muestra el valor del Joker.
     */
    public void mostrar() {
        System.out.println("Joker con valor: " + valor);
    }

    /**
     * Representación en String del Joker.
     * 
     * @return cadena representando el Joker.
     */
    public String toString() {
        return "Joker con valor: " + valor;
    }
    
    /**
     * Obtiene el puntaje del joker.
     * 
     * @return el puntaje que tiene el Joker.
     */
    public int obtenerPuntajeJoker() {
    	return 50;
    }
}
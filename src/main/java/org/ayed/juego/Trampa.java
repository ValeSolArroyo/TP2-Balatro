package org.ayed.juego;

import java.util.Random;
import org.ayed.tda.numeroGrande.NumeroGrande;

public class Trampa {

    private static Carta[] mejorManoGlobal;
    private static int mejorPuntajeGlobal;

    // Fuerza Bruta
    /**
     * Encuentra la mejor combinación de 5 cartas entre 10 posibles, utilizando
     * fuerza bruta.
     *
     * @param cartasMano   Arreglo de 10 cartas disponibles.
     * @param matrizGlobal Matriz 52x52 de sinergias.
     * @param mazo         El mazo original (para buscar indices).
     * @return Arreglo con las 5 cartas que generan el mejor puntaje.
     * @throws IllegalArgumentException Si el arreglo no contiene exactamente 10 cartas.
     */
    public static Carta[] fuerzaBrutaConSinergia(Carta[] cartasMano, int[][] matrizGlobal, Mazo mazo) {
        int[][] matriz10 = Mazo.construirMatriz10(cartasMano, matrizGlobal, mazo);
        return mejorManoFuerzaBruta(cartasMano, matriz10);
    }

    /**
     * Metodo principal de fuerza bruta.
     */
    public static Carta[] mejorManoFuerzaBruta(Carta[] cartasMano, int[][] matriz10) {
        if (cartasMano == null || cartasMano.length != 10) {
            throw new IllegalArgumentException("Se requieren exactamente 10 cartas.");
        }

        mejorManoGlobal = new Carta[5];
        mejorPuntajeGlobal = -1;

        boolean[] usados = new boolean[cartasMano.length];
        Carta[] combinacionActual = new Carta[5];

        backtrack(cartasMano, 5, 0, usados, combinacionActual, matriz10, cartasMano);

        return mejorManoGlobal;
    }

    /**
     * Método recursivo para generar todas las combinaciones posibles de 5 cartas
     * entre 10, y calcular el puntaje de cada combinación.
     *
     * @param cartas          Arreglo de 10 cartas disponibles.
     * @param k               Cantidad de cartas a seleccionar (5).
     * @param nivel           Nivel actual de la recursión.
     * @param usados          Arreglo booleano para marcar cartas ya usadas.
     * @param combinacionActual Arreglo para almacenar la combinación actual.
     * @param matriz10        Matriz de sinergias entre las cartas seleccionadas.
     * @param referencia      Referencia a las cartas originales para buscar índices.
     */
    private static void backtrack(Carta[] cartas, int k, int nivel, boolean[] usados, Carta[] combinacionActual, int[][] matriz10, Carta[] referencia) {
        if (nivel == k) {
            int puntaje = puntajeMano(combinacionActual, matriz10, referencia);
            if (puntaje > mejorPuntajeGlobal) {
                mejorPuntajeGlobal = puntaje;
                System.arraycopy(combinacionActual, 0, mejorManoGlobal, 0, k);
            }
            return;
        }

        for (int i = 0; i < cartas.length; i++) {
            if (!usados[i]) {
                usados[i] = true;
                combinacionActual[nivel] = cartas[i];
                backtrack(cartas, k, nivel + 1, usados, combinacionActual, matriz10, referencia);
                usados[i] = false;
            }
        }
    }

    private static int puntajeMano(Carta[] mano, int[][] matriz10, Carta[] referencia) {
        int suma = 0;

        // Sumar valores base
        for (Carta carta : mano) {
            suma += carta.puntaje();
        }

        // Sumar sinergias entre pares
        for (int i = 0; i < mano.length; i++) {
            for (int j = i + 1; j < mano.length; j++) {
                int idx1 = buscarIndice(referencia, mano[i]);
                int idx2 = buscarIndice(referencia, mano[j]);
                suma += matriz10[idx1][idx2];
            }
        }

        return suma;
    }

    private static int buscarIndice(Carta[] arreglo, Carta objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].mismaCarta(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    
    // Algoritmo Generativo
    /**
     * Genera una cantidad dada de manos aleatorias y devuelve la mejor según puntaje total.
     *
     * @param cartasDisponibles 	Arreglo de 10 cartas disponibles.
     * @param cantidadManos     	Cantidad de manos a generar.
     * @return Mano con el mejor puntaje total, que implica el valor intrínseco sumado a la sinergía de las cartas.
     */
    public Mano tramapaAlgoritmoGenerativo(Carta[] cartasDisponibles, int cantidadManos) {
        Random rnd = new Random();
        Mano mejorMano = null;
        NumeroGrande mejorPuntaje = new NumeroGrande("0");

        for (int i = 0; i < cantidadManos; i++) {
            // Seleccionar 5 cartas aleatorias sin repetición
            Carta[] manoAleatoria = seleccionarCartasAleatorias(cartasDisponibles, 5, rnd);

            // Crear objeto Mano con esas cartas
            Mano manoTemporal = new Mano(manoAleatoria);

            // Calcular puntaje de esa mano
            NumeroGrande puntaje = manoTemporal.calcularPuntajeTotal();

            // Verificar si es mejor que la mejor actual
            if (puntaje.comparar(mejorPuntaje) > 0) {
                mejorPuntaje = new NumeroGrande(puntaje.toString());
                mejorMano = manoTemporal;
            }
        }

        return mejorMano;
    }

    /**
     * Selecciona una cantidad de cartas al azar desde un conjunto sin repetir.
     *
     * @param cartasDisponibles 	Arreglo de cartas de origen.
     * @param cantidad          	Cantidad de cartas a seleccionar.
     * @param random            	Objeto Random para aleatoriedad.
     * @return Arreglo con las cartas seleccionadas.
     */
    private Carta[] seleccionarCartasAleatorias(Carta[] cartasDisponibles, int cantidad, Random random) {
        Carta[] seleccionadas = new Carta[cantidad];
        boolean[] usadas = new boolean[cartasDisponibles.length];
        int seleccionCount = 0;

        while (seleccionCount < cantidad) {
            int idx = random.nextInt(cartasDisponibles.length);
            if (!usadas[idx]) {
                seleccionadas[seleccionCount++] = cartasDisponibles[idx];
                usadas[idx] = true;
            }
        }

        return seleccionadas;
    }
}
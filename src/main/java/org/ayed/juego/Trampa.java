package org.ayed.juego;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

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
     * @param grafoSinergia Matriz 52x52 de sinergias.
     * @param mazo         El mazo original (para buscar indices).
     * @return Arreglo con las 5 cartas que generan el mejor puntaje.
     * @throws IllegalArgumentException Si el arreglo no contiene exactamente 10 cartas.
     */
    public static Carta[] mejorManoFuerzaBruta(Carta[] cartasMano, int[][] grafoSinergia, Mazo mazo) {
        int[][] matriz10 = Mazo.construirMatriz10(cartasMano, grafoSinergia, mazo);
        return fuerzaBrutaConSinergia(cartasMano, matriz10);
    }

    /**
     * Metodo principal de fuerza bruta.
     */
    public static Carta[] fuerzaBrutaConSinergia(Carta[] cartasMano, int[][] matriz10) {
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

    /**
     * Calcula el puntaje total de una mano de cartas, sumando el valor base de cada carta
     * y la sinergia entre todos los pares de cartas según una matriz de sinergias.
     *
     * @param mano Arreglo de 10 cartas seleccionadas cuya puntuación se desea calcular.
     * @param matriz10 Matriz de sinergias 10x10 entre las cartas
     * @param referencia Arreglo de 52 cartas del mazo original, usado para mapear cada carta de la mano a su índice en la matriz de sinergias.
     *
     * @post 
     * Devuelve un valor entero igual a la suma del puntaje base de cada carta en `mano` más
     * la suma de las sinergias entre todos los pares únicos de cartas (sin repetir combinaciones).
     */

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

    /**
     *
     * @param cartas Arreglo de cartas donde se quiere buscar.
     * @param objetivo La carta a buscar.
     * 
     * @pre 
     * - `cartas` no es null.
     * - `objetivo` no es null.
     *
     * @post 
     * Devuelve el índice de la primera carta en `cartas` que coincide con `objetivo`
     * según `mismaCarta`, o -1 si no se encuentra.
     */

    private static int buscarIndice(Carta[] cartas, Carta objetivo) {
        int i = 0;
        boolean encontrado = false;

        while (i < cartas.length && !encontrado) {
            if (cartas[i].mismaCarta(objetivo))
                encontrado = true;
            else
                i++;
        }

        return encontrado ? i : -1;
    }

    /**
     * Selecciona las 5 mejores cartas de una mano de 10 usando un algoritmo Greedy,
     * que elige primero la carta con mayor sinergia total, y luego agrega iterativamente
     * la siguiente carta con mejor sinergia respecto a las ya seleccionadas.
     *
     * @param cartasMano Arreglo de 10 cartas disponibles para formar la mano.
     * @param grafoSinergia Matriz de sinergias 52x52 entre todas las cartas del mazo.
     * @param mazo Referencia al mazo original de donde provienen las cartas.
     *
     * @return arreglo de las 5 cartas seleccionadas 
     */

    public static Carta[] mejorManoGreedy(Carta[] cartasMano, int[][] grafoSinergia, Mazo mazo) {
        int[][] matriz10 = Mazo.construirMatriz10(cartasMano, grafoSinergia, mazo);
        boolean[] usados = new boolean[10];
        Carta[] seleccionadas = new Carta[5];
        int seleccionadasCount = 0;

        // 1. Elegir la carta con mayor sinergia total
        int mejorIndice = -1;
        int mejorValor = -1;
        for (int i = 0; i < 10; i++) {
            int total = cartasMano[i].puntaje(); // Puntaje base de la carta
            for (int j = 0; j < 10; j++) {
                if (i != j) total += matriz10[i][j];
            }
            if (total > mejorValor) {
                mejorValor = total;
                mejorIndice = i;
            }
        }

        seleccionadas[seleccionadasCount++] = cartasMano[mejorIndice];
        usados[mejorIndice] = true;

        // Elegir las 4 cartas restantes
        while (seleccionadasCount < 5) {
            int mejorSigIndice = -1;
            int mejorSinergia = -1;

            for (int i = 0; i < 10; i++) {
                if (!usados[i]) {
                    int puntajeTotal = cartasMano[i].puntaje();
                    for (int j = 0; j < 10; j++) {
                        if (usados[j]) {
                            puntajeTotal += matriz10[i][j];
                        }
                    }
                    if (puntajeTotal > mejorSinergia) {
                        mejorSinergia = puntajeTotal;
                        mejorSigIndice = i;
                    }
                }
            }

            seleccionadas[seleccionadasCount++] = cartasMano[mejorSigIndice];
            usados[mejorSigIndice] = true;
        }

        return seleccionadas;
    }


    /**
     * Genera una cantidad dada de manos aleatorias y devuelve la mejor según puntaje total.
     *
     * @param cantidadManos         Cantidad de manos a generar.
     * @return Mano con el mejor puntaje total, que implica el valor intrínseco sumado a la sinergía de las cartas.
     */
    public static Mano algoritmoGenerativo(int cantidadManos) {
        Mazo mazoTrampa = new Mazo();
        Random rnd = new Random();
        //Creo nueva mano aleatoria
        Mano mejorMano = new Mano(mazoTrampa.repartir(10));
        NumeroGrande mejorPuntaje = new NumeroGrande("0");
        mejorMano.setterCartasTrampa(seleccionarCartasAleatorias(mejorMano.cartasEnMano(), 5, rnd));
        mejorPuntaje = mejorMano.calcularPuntajeTotal();

        for (int i = 0; i < cantidadManos - 1; i++) {
            Mano manoTemporal = new Mano(mazoTrampa.repartir(10));
            NumeroGrande puntajeTemporal = new NumeroGrande("0");
            manoTemporal.setterCartasTrampa(seleccionarCartasAleatorias(manoTemporal.cartasEnMano(), 5, rnd));
            puntajeTemporal = manoTemporal.calcularPuntajeTotal();
            // Verifica si es mejor que la mejor actual
            if (puntajeTemporal.comparar(mejorPuntaje) > 0) {
                mejorMano = manoTemporal;
                mejorPuntaje = puntajeTemporal;
            }
        }
        return mejorMano;
    }
    /**
     * Selecciona una cantidad de cartas al azar desde un conjunto sin repetir.
     *
     * @param cartasDisponibles     Arreglo de cartas de origen.
     * @param cantidad              Cantidad de cartas a seleccionar.
     * @param random                Objeto Random para aleatoriedad.
     * @return Arreglo con las cartas seleccionadas.
     */
    public static Carta[] seleccionarCartasAleatorias(Carta[] cartasDisponibles, int cantidad, Random random) {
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
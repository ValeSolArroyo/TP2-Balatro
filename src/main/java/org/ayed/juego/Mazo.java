package org.ayed.juego;

import java.util.Set;

import org.ayed.tda.lista.Lista;

public class Mazo {
    private static final int CARTAS_MAZO = 52;
    public static final int CARTAS_MANO = 10;

    private Carta[] mazo;
    private int cantidadCartas;

    private int seed = 12345; // Semilla inicial

    /**
     * Constructor de mazo. Crea un mazo de 52 cartas mezcladas.
     */
    public Mazo() {
        this.mazo = new Carta[CARTAS_MAZO];
        this.cantidadCartas = 0;
        this.formarMazo();
    }

    /**
     * Inicializa el mazo con 52 cartas con los 4 palos y los 13 números y los mezcla.
     */
    public void formarMazo() {
        char[] palos = { '♥', '♦', '♣', '♠' };
        int[] numeros = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14 };

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 13; j++) {
                mazo[cantidadCartas] = new Carta(numeros[j], palos[i]);
                cantidadCartas++;
            }
        }
        mezclarMazo();
    }

    // BIBLIOGRAFIA: estas funciones fueron adaptadas de Internet

    /**
     * Mezcla las cartas del mazo usando un generador aleatorio.
     */
    public void mezclarMazo() {
        for (int i = cantidadCartas - 1; i > 0; i--) {
            int j = numeroAleatorio(0, i);

            Carta temp = mazo[i];
            mazo[i] = mazo[j];
            mazo[j] = temp;
        }
    }

    /**
     * Genera un nuevo número aleatorio basado en una semilla.
     *
     * @return Número aleatorio.
     */
    private int siguienteRandom() {
        seed = (seed * 1103515245 + 12345) & 0x7fffffff;
        return seed;
    }

    /**
     * Genera un número aleatorio en un rango.
     *
     * @param min   Valor mínimo.
     * @param max   Valor máximo.
     * @return Número aleatorio en el rango.
     */
    private int numeroAleatorio(int min, int max) {
        return min + (siguienteRandom() % (max - min + 1));
    }

    // FIN BIBLIOGRAFIA

    /**
     * Imprime todas las cartas del mazo actual.
     */
    public void imprimir() {
        for (int i = 0; i < cantidadCartas; i++) {
            System.out.println(mazo[i].numero() + " " + mazo[i].palo());
        }
    }


    /**
     * Reparte una cantidad específica de cartas desde el mazo.
     *
     * @param cantMazo  Cantidad de cartas a repartir.
     * @return Arreglo con las cartas repartidas.
     */
    public Carta[] repartir(int cantMazo) {
        Carta[] mano = new Carta[cantMazo];
        for (int i = 0; i < cantMazo; i++) {
            mano[i] = mazo[cantidadCartas - 1];
            cantidadCartas--;
        }
        return mano;
    }

    /**
     * Calcula una matriz de sinergías entre todas las combinaciones posibles de dos cartas del mazo.
     *
     * @param numeroAleatorio   Valor aleatorio que influye en el cálculo de sinergia.
     * @return Matriz de sinergías de 52x52 entre todas las cartas del mazo.
     */
    public int[][] sinergiaEntreCartas(int numeroAleatorio) {
        int[][] sinergias = new int[52][52];

        for (int i = 0; i < 52; i++) {
            for (int j = i + 1; j < 52; j++) {
                int valor = mazo[i].sinergia(mazo[j], numeroAleatorio);
                sinergias[i][j] = valor;
                sinergias[j][i] = valor; // simétrico
            }
        }

        return sinergias;
    }

    /**
     * Busca una carta específica en el mazo.
     *
     * @param objetivo Carta a buscar.
     * @return Índice de la carta en el mazo, o -1 si no se encuentra.
     */
    public int buscarCarta(Carta objetivo) {
        int i = 0;
        boolean encontrado = false;

        while (i < 52 && !encontrado) {
            if (mazo[i].mismaCarta(objetivo))
                encontrado = true;
            else
                i++;
        }

        return encontrado ? i : -1;
    }

    /**
     * Construye una matriz de sinergías de 10x10 entre las cartas de una mano de 10 cartas.
     *
     * @param cartas    Arreglo de 10 cartas.
     * @param matriz52  Matriz de sinergías de 52x52.
     * @param mazo     Mazo del que se obtienen las cartas.
     * @return Matriz de sinergías de 10x10.
     */
    public static int[][] construirMatriz10(Carta[] cartas, int[][] matriz52, Mazo mazo) {
        int[][] matriz10 = new int[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int idxI = mazo.buscarCarta(cartas[i]);
                int idxJ = mazo.buscarCarta(cartas[j]);
                matriz10[i][j] = matriz52[idxI][idxJ];
            }
        }

        return matriz10;
    }

    public void mostrarCartas(){
        System.out.println("Cartas del Mazo");
        for(int i = 0; i < cantidadCartas; i ++){
            if(i == 0)
                System.out.print("{ " + mazo[i].numero() +"" + mazo[i].palo() + ",");
            else if (i == cantidadCartas - 1)
                System.out.print(" " + mazo[i].numero() +"" + mazo[i].palo() + " }");
            else
                System.out.print(" " + mazo[i].numero() +"" + mazo[i].palo() + ",");
        }
        System.out.println(" ");
    }

    /**
     * Crea un nuevo mazo excluyendo las cartas dadas como parámetro.
     *
     * @param reparitidas Cartas que no deben estar en el mazo.
     * @param reincorporadas Caratas que deben estar en el mazo.
     * actualiza mazo con las cartas repartidas eliminadas de el,
     * y las repartidas inicialmente que no se pusieorn en la mano, reincorporadas
     */
    public void actualizarConTrampa(Carta[] repartidas, Carta[] reincorporadas) {
        eliminarCartasDuplicadas(repartidas, reincorporadas);
        reemplazarCartasRepartidas(repartidas, reincorporadas);
    }

    /**
     * Elimina de reincorporadas las cartas que también están en repartidas.
     */
    private void eliminarCartasDuplicadas(Carta[] repartidas, Carta[] reincorporadas) {
        int i = 0;
        while (i < reincorporadas.length) {
            if (reincorporadas[i] != null && contieneCarta(repartidas, reincorporadas[i])) {
                // Eliminar carta duplicada poniéndola como null
                reincorporadas[i] = null;
            }
            i++;
        }
    }

    /**
     * Modifica el mazo eliminando cartas repartidas.
     * Las reemplaza con cartas de reincorporadas si hay disponibles.
     * Si se acaban las reincorporadas, reemplaza con cartas del final del mazo.
     */
    private void reemplazarCartasRepartidas(Carta[] repartidas, Carta[] reincorporadas) {
        int i = 0;
        int idxReincorporadas = 0;

        while (i < cantidadCartas) {
            if (contieneCarta(repartidas, mazo[i])) {
                if (idxReincorporadas < reincorporadas.length && reincorporadas[idxReincorporadas] != null) {
                    // Reemplazar con carta de reincorporadas
                    mazo[i] = reincorporadas[idxReincorporadas];
                    reincorporadas[idxReincorporadas] = null; // Marcar como usada
                    idxReincorporadas++;
                } else {
                    // Reemplazar con última carta del mazo
                    cantidadCartas--;
                    mazo[i] = mazo[cantidadCartas];
                    continue; // Volver a revisar la posición actual
                }
            }
            i++;
        }
    }

    /**
     * Verifica si una carta está presente en un arreglo.
     */
    private boolean contieneCarta(Carta[] arreglo, Carta carta) {
        int i = 0;
        while (i < arreglo.length) {
            if (arreglo[i] != null && arreglo[i].mismaCarta(carta)) {
                return true;
            }
            i++;
        }
        return false;
    }




}
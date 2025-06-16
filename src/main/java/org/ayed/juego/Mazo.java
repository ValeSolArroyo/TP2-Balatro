package org.ayed.juego;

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
     * @param min 	Valor mínimo.
     * @param max 	Valor máximo.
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
     * Reparte una mano de 10 cartas.
     * 
     * @return Arreglo con las 10 cartas de la mano.
     */
    public Carta[] repartirMano() {
        Carta[] mano = new Carta[CARTAS_MANO];

        for (int i = 0; i < CARTAS_MANO; i++) {
            mano[i] = mazo[cantidadCartas - 1];
            cantidadCartas--;
        }

        return mano;
    }

    /**
     * Reparte una cantidad específica de cartas desde el mazo.
     * 
     * @param cantmazo 	Cantidad de cartas a repartir.
     * @return Arreglo con las cartas repartidas.
     */
    public Carta[] repartir(int cantmazo) {
        Carta[] mano = new Carta[cantmazo];
        for (int i = 0; i < cantmazo; i++) {
            mano[i] = mazo[cantidadCartas - 1];
            cantidadCartas--;
        }
        return mano;
    }

    /**
     * Calcula una matriz de sinergías entre todas las combinaciones posibles de dos cartas del mazo.
     * 
     * @param numeroAleatorio 	Valor aleatorio que influye en el cálculo de sinergia.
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
    public static int buscarCartaEnMazo(Mazo mazo, Carta objetivo) {
        for (int i = 0; i < 52; i++) {
            if (mazo.getCarta(i).mismaCarta(objetivo)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Obtiene una carta específica del mazo por su índice.
     * 
     * @param i Índice de la carta a obtener.
     * @return Carta en el índice especificado.
     */
    public Carta getCarta(int i) {
        return mazo[i];
    }

    /**
     * Construye una matriz de sinergías de 10x10 entre las cartas de una mano de 10 cartas.
     * 
     * @param cartas 	Arreglo de 10 cartas.
     * @param matriz52 	Matriz de sinergías de 52x52.
     * @param mazo 		Mazo del que se obtienen las cartas.
     * @return Matriz de sinergías de 10x10.
     */
    public static int[][] construirMatriz10(Carta[] cartas, int[][] matriz52, Mazo mazo) {
        int[][] matriz10 = new int[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int idxI = Mazo.buscarCartaEnMazo(mazo, cartas[i]);
                int idxJ = Mazo.buscarCartaEnMazo(mazo, cartas[j]);
                matriz10[i][j] = matriz52[idxI][idxJ];
            }
        }

        return matriz10;
    }
}
package org.ayed.juego;

public class Joker {

    public static final String BALLOON = "Balloon";
    public static final String BASEBALL_CARD = "Baseball Card";
    public static final String BLOODSTONE = "Bloodstone";
    public static final String BULL = "Bull";
    public static final String CERAMIC_JAR = "Ceramic Jar";
    public static final String FLASH_CARD = "Flash Card";
    public static final String FOSSIL = "Fossil";
    public static final String JUGGLER = "Juggler";
    public static final String MIME = "Mime";
    public static final String MIMEOGRAPH = "Mimeograph";

    private String nombre;
    private int valor;


    /**
     * Constructor del Joker.
     *
     * @param valor Valor del Joker.
     */
    public Joker(String nombre, int valor) {
        this.nombre = nombre;
        this.valor = valor;
    }

    /**
     * Obtiene el valor del Joker.
     *
     * @return valor del Joker.
     */
    public int valor() {
        return valor;
    }


    /**
     * Obtiene el nombre del Joker.
     *
     * @return nombre del Joker.
     */
    public String nombre() {
        return nombre;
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

    /*
     * postCondicion: devuelve si el joker es valido
     */
    public static boolean esValido(String jokerNombre) {
        return jokerNombre.equals(BALLOON) ||
                jokerNombre.equals(BASEBALL_CARD) ||
                jokerNombre.equals(BLOODSTONE) ||
                jokerNombre.equals(BULL) ||
                jokerNombre.equals(CERAMIC_JAR) ||
                jokerNombre.equals(FLASH_CARD) ||
                jokerNombre.equals(FOSSIL) ||
                jokerNombre.equals(JUGGLER) ||
                jokerNombre.equals(MIME) ||
                jokerNombre.equals(MIMEOGRAPH);
    }

    //inicializa los Jokeres disponibles que tiene el jugador para elegir
    public static Joker[] inicializarJokers() {
        Joker balloon = new Joker("Balloon", 4);
        Joker baseballCard = new Joker("Baseball Card", 2);
        Joker bloodstone = new Joker("Bloodstone", 5);
        Joker bull = new Joker("Bull", 3);
        Joker ceramicJar = new Joker("Ceramic Jar", 1);
        Joker flashCard = new Joker("Flash Card", 3);
        Joker fossil = new Joker("Fossil", 2);
        Joker juggler = new Joker("Juggler", 4);
        Joker mime = new Joker("Mime", 1);
        Joker mimeograph = new Joker("Mimeograph", 5);

        Joker[] JokersIniciales= new Joker[] {balloon, baseballCard, bloodstone, bull, ceramicJar,flashCard, fossil, juggler, mime, mimeograph};

        return JokersIniciales;
    }
}
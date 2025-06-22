package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class Mano {

    private static final int MAX_CARTAS_JUGANDO = 5;
    private static final int MAX_CARTAS_MANO = 10;
    private static final int JOKERS = 10;
    private static final int JOKERS_USADOS = 5;

    private Carta[] cartasMano;
    private Carta[] cartasJugando;
    private int cantCartasJugando;
    private Joker[] jokers;
    private Joker[] jokersUsados;
    private int jokersJugando;
    private NumeroGrande puntajeTotal;
    private int[][] SinergiaCartaJugando;

    /**
     * Constructor de Mano.
     *
     * @param cartasMano    Vector de cartas correspondiente a la mano, máximo 10 cartas.
     */
    public Mano(Carta[] cartasMano) {
        this.cartasMano = cartasMano;
        this.cartasJugando = new Carta[5];
        this.cantCartasJugando = 0;
        this.jokers = Joker.inicializarJokers();
        this.jokersUsados = new Joker[5];
        this.jokersJugando = 0;
        this.puntajeTotal = new NumeroGrande("0");
    }

    /**
     * Devuelve el vector de las cartas en mano.
     *
     * @return Cartas en mano.
     */
    public Carta[] cartasEnMano() {
        return cartasMano;
    }

    public void modificarCarta(Carta carta, int indice) {
        cartasMano[indice] = carta;
    }

    /**
     * Agrega una carta a las cartas que están en juego.
     *
     * @param carta     Carta a agregar.
     */
    public void agregarCarta(Carta carta) {
        if (cartaYaAgregada(carta)) {
            System.out.println("La carta " + carta.numero() + "" + carta.palo() + " ya estaba agregada");
        } else if (cantCartasJugando < MAX_CARTAS_JUGANDO) {
            cartasJugando[cantCartasJugando++] = carta;
        } else {
            System.out.println("Ya hay 5 cartasJugando en la mano.");
        }
    }

    /**
     * Verifica si una carta ya fue agregada al conjunto de cartas jugando.
     *
     * @param carta     Carta a verificar.
     * @return true si la carta ya está agregada, false de lo contrario.
     */
    private boolean cartaYaAgregada(Carta carta) {
        boolean agregada = false;
        int i = 0;
        while (i < cantCartasJugando && !agregada) {
            agregada = carta.mismaCarta(cartasJugando[i]);
            i++;
        }
        return agregada;
    }

    /**
     * Devuelve la carta en la posición indicada.
     *
     * @param posicion  Índice de la carta, de 0 a 9.
     * @return Carta en la posición.
     * @throws IllegalArgumentException si la posición es inválida.
     */
    public Carta obtenerCarta(int posicion) {
        if (posicion < 0 || posicion >= MAX_CARTAS_MANO)
            throw new IllegalArgumentException("El número de carta es inválido");

        return cartasMano[posicion];
    }

    /**
     * Suma el puntaje de las cartas que están en juego.
     *
     * @return Puntaje total de cartas en juego.
     */
    public NumeroGrande puntajeCartas() {
        int suma = 0;
        for (int i = 0; i < cantCartasJugando; i++) {
            suma += cartasJugando[i].puntaje();
        }
        return new NumeroGrande(String.valueOf(suma));
    }

    /**
     * Calcula el puntaje total de la mano, teniendo en cuenta el valor propio de la carta, la sinergía y que luego eso se multiplica por el valor de los Jokers.
     *
     * @return Puntaje total.
     */
    public NumeroGrande calcularPuntajeTotal() {
        NumeroGrande puntajeCartas = puntajeCartas();
        NumeroGrande puntajeComodines = puntajeJokers();

        if(jokersJugando == 0){
            puntajeTotal = puntajeCartas;
        }
        else{
            puntajeTotal = puntajeCartas.multiplicar(puntajeComodines);
        }
        return puntajeTotal;
    }

    /**
     * Devuelve la cantidad de cartas que están en juego.
     *
     * @return Cantidad de cartas que están en juego.
     */
    public int cantCartasJugando() {
        return cantCartasJugando;
    }

    /**
     * Descarta las cartas que están en juego en base a las posiciones indicadas.
     *
     * @param descartes        Vector de strings con posiciones a descartar.
     * @param cantDescartes     Cantidad de descartes.
     */
    public void descartar(String[] descartes, int cantDescartes) {
        boolean[] aEliminar = new boolean[cantCartasJugando]; // para marcar qué posiciones eliminar

        // Marcar posiciones a eliminar
        for (int i = 0; i < cantDescartes; i++) {
            int pos = Integer.parseInt(descartes[i]);
            if (pos >= 0 && pos < cantCartasJugando)
                aEliminar[pos] = true;
        }

        // Reacomoda el vector en un solo recorrido
        int nuevoIndice = 0;
        for (int i = 0; i < cantCartasJugando; i++) {
            if (!aEliminar[i]) {
                cartasJugando[nuevoIndice] = cartasJugando[i];
                nuevoIndice++;
            }
        }

        cantCartasJugando = nuevoIndice;
    }

    public void removerCarta(Carta carta) {
        for (int i = 0; i < cantCartasJugando; i++) {
            if (cartasJugando[i].mismaCarta(carta)) {
                // Reacomoda las cartas
                for (int j = i; j < cantCartasJugando - 1; j++) {
                    cartasJugando[j] = cartasJugando[j + 1];
                }
                cartasJugando[--cantCartasJugando] = null;
                return;
            }
        }
    }


    /**
     * Muestra las cartas repartidas en la mano.
     */
    public void mostrarCartasMano() {
        System.out.println("Cartas repartidas en la mano: { ");
        for (int i = 0; i < MAX_CARTAS_MANO; i++)
            System.out.println("Carta " + i + ": " + cartasMano[i].numero() + " " + cartasMano[i].palo());

        System.out.println("}");
    }

    /**
     * Muestra las cartas seleccionadas de la mano.
     */
    public void mostrarCartasJugando() {
        System.out.println("Cartas seleccionadas de la mano: { ");
        for (int i = 0; i < cantCartasJugando; i++)
            System.out.println("Carta " + i + ": " + cartasJugando[i].numero() + cartasJugando[i].palo());

        System.out.println("}");
    }

    /**
     * Usa los Jokers indicados.
     *
     * @param jokersAUsar   Vector con nombres de jokers a usar (válidos, máximo 5).
     * @param cantidad      Cantidad de jokers a usar.
     * @throws IllegalArgumentException si el nombre es inválido, ya está en uso o si supera el máximo de Jokers a jugar.
     */
    public void usarJoker(String[] jokersAUsar, int cantidad) {
        String nombre;
        boolean inputValido;
        boolean yaUsado;
        for (int i = 0; i < cantidad; i++) {
            nombre = jokersAUsar[i];
            inputValido = Joker.esValido(nombre);
            yaUsado = jokerEnUso(nombre);

            boolean valido = true;
            if (jokersJugando == JOKERS_USADOS) {
                System.out.println("Podes tener como máximo 5 jokers en uso. Saca uno para agregar otro.");
                valido = false;
            } else if (!inputValido) {
                System.out.println("El nombre no es válido.");
                valido = false;
            } else if (yaUsado) {
                System.out.println("El joker ya está en uso.");
                valido = false;
            }

            if (valido == true){
                Joker jokerPedido = buscarJoker(nombre);
                jokersUsados[jokersJugando] = jokerPedido;
                jokersJugando++;
            }
        }
    }

    /**
     * Busca un joker por nombre.
     *
     * @param nombre    Nombre del joker.
     * @return El joker encontrado o null en caso de que no exista.
     */
    private Joker buscarJoker(String nombre) {
        int i = 0;
        boolean encontrado = false;
        Joker jokerBuscado = null;

        while (!encontrado && i < JOKERS) {
            if (jokers[i].nombre().equals(nombre)) {
                jokerBuscado = jokers[i];
                encontrado = true;
            }
            i++;
        }
        return jokerBuscado;
    }

    /**
     * Indica si un joker está en uso.
     *
     * @param nombre    Nombre del joker.
     * @return true si está en uso, false si no lo está.
     */
    public boolean jokerEnUso(String nombre) {
        boolean enUso = false;
        for (int i = 0; i < jokersJugando && !enUso; i++) {
            if (jokersUsados[i].nombre().equals(nombre)) {
                enUso = true;
            }
        }
        return enUso;
    }

    /**
     * Quita Jokers indicados del vector de uso.
     *
     * @param jokersAEliminar   Vector con nombres de Jokers a eliminar.
     * @param cantidad          Cantidad a eliminar.
     * @throws IllegalArgumentException si no hay jokers en uso o si el nombre es inválido.
     */
    public void noUsarJoker(String[] jokersAEliminar, int cantidad) {
        String nombre;
        boolean inputValido;

        for (int i = 0; i < cantidad; i++) {
            nombre = jokersAEliminar[i];
            inputValido = Joker.esValido(nombre);

            if (jokersJugando == 0) {
                System.out.println("No tenés ningún comodín en uso.");
            } else if (!inputValido) {
                System.out.println("El nombre no es válido.");
            } else {
                sacar(nombre);
            }
        }
    }

    /**
     * Quita un Joker del vector por nombre.
     *
     * @param nombreComodin     Nombre del Joker a sacar.
     */
    private void sacar(String nombreComodin) {
        int i = 0;
        boolean eliminado = false;

        while (!eliminado && i < jokersJugando) {
            if (jokersUsados[i].nombre().equals(nombreComodin)) {
                eliminarJoker(i);
                eliminado = true;
            }
            i++;
        }
    }

    /**
     * Elimina un Joker del vector, en la posición indicada.
     *
     * @param posicion  Posición válida a eliminar.
     */
    private void eliminarJoker(int posicion) {
        if (jokersJugando == 1 || posicion == jokersJugando - 1) {
            jokersJugando--;
        } else {
            jokersUsados[posicion] = jokersUsados[jokersJugando - 1];
            jokersJugando--;
        }
    }

    /**
     * Muestra todos los Jokers disponibles.
     */
    public void mostrarJokers() {
        System.out.println("Jokers disponibles: ");
        System.out.print("{  ");
        String nombre;
        int valor;
        for (int i = 0; i < JOKERS; i++) {
            nombre = jokers[i].nombre();
            valor = jokers[i].valor();
            System.out.print("  " + nombre + ": valor = " + valor + "  ");
        }
        System.out.print("} ");
    }

    /**
     * Muestra los Jokers en uso.
     */
    public void mostrarJokersUsados() {
        System.out.println("Jokers en uso: ");
        System.out.print("{  ");
        String nombre;
        int valor;
        for (int i = 0; i < jokersJugando; i++) {
            nombre = jokersUsados[i].nombre();
            valor = jokersUsados[i].valor();
            System.out.print(nombre + ": valor:" + valor + "  ");
        }
        System.out.println("}");
    }

    /**
     * Devuelve la cantidad de puntos de los Jokers en uso.
     *
     * @return Puntaje de los Jokers usados.
     */
    public NumeroGrande puntajeJokers() {
        int puntos = 0;
        for (int i = 0; i < jokersJugando; i++) {
            puntos += jokersUsados[i].valor();
        }
        return new NumeroGrande(String.valueOf(puntos));
    }

    /**
     * Devuelve un Joker disponible en la posición indicada.
     *
     * @param i Índice del Joker a obtener, de 0 a 9.
     * @return Joker en la posición indicada o null si no es válido.
     */
    public Joker obtenerJokerDisponible(int i) {
        if (i >= 0 && i < JOKERS) {
            return jokers[i];
        }
        return null;
    }

    /**
     * Muestra el puntaje total alcanzado en esta mano.
     */
    public void mostrarPuntajeTotal() {
        System.out.println("Tu puntaje alcanzado en esta mano es: " + puntajeTotal.toString());
    }

    /**
     * Setea las cartas jugadas por la trampa.
     *
     * @param mejoreCartas  Vector con las mejores cartas.
     */
    public void setterCartasTrampa(Carta[] mejoreCartas) {
        cartasJugando = mejoreCartas;
        cantCartasJugando = MAX_CARTAS_JUGANDO;
    }

    /**
     * Setea el PuntajeTotal.
     *
     * @param puntajeTotal  PuntajeTotal a asignar
     */
    public void setterPuntajeTotal(NumeroGrande puntajeTotal){
        this.puntajeTotal = puntajeTotal;
    }

    /**
     * Setea el PuntajeTotal.
     *
     * @param posicion  posicion donde esta la carta deseada en el vector cartasJugando
     * @return carta  en la posicion indicada
     */
    public Carta obtenerCartaJugando(int posicion) {
        if (posicion < 0 || posicion >= cantCartasJugando) {
            throw new IllegalArgumentException("Posición inválida en cartas jugando");
        }
        return cartasJugando[posicion];
    }

    /**
     *
     * @param numeroAleatorio  posicion donde esta la carta deseada en el vector cartasJugando
     *  Arma la matriz de sinergias y la imprime
     */
    public void mostrarSinergiaCartasJugando(int numeroAleatorio) {
        int[][] sinergias = new int[5][5];

        for (int i = 0; i < cantCartasJugando; i++) {
            for (int j = i + 1; j < cantCartasJugando; j++) {
                int valor = cartasJugando[i].sinergia(cartasJugando[j], numeroAleatorio);
                sinergias[i][j] = valor;
                sinergias[j][i] = valor; // simétrico
                System.out.println("Sinergia: " + sinergias[i][j]);
            }
        }
    }


}
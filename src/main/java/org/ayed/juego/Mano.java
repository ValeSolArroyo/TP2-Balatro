package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class Mano {
    private static final int MAX_CARTAS_JUGADA = 5;
	private static final int MAX_CARTAS = 10;

    private Carta[] cartas;
    private int cantidadCartas = 0;
    private Joker[] jokers;
	private Joker[] jokersUsados;
	int jokersJugando;
    private NumeroGrande puntajeTotal;


    /*
     * Constructor Mano
     */
    public Mano(){
        this.cartas = new Carta[5];
        this.cantidadCartas = 0;
        this.jokers = Joker.inicializarJokers();
        this.jokersUsados = new Joker[5];
        this.jokersJugando = 0;
        this.puntajeTotal = new NumeroGrande("0");
    }

    /**
     * Agrega carta o Joker a la mano.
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
     * Suma el valor de las cartas en la mano.
     * 
     * @return el total del puntaje de las cartas.
     */
    public int calcularValorCartas() {
        int suma = 0;
        for (int i = 0; i < cantidadCartas; i++) {
            suma += cartas[i].puntaje();
        }
        return suma;
    }

    /**
     * Calcula el puntaje total de la mano.
     * 
     * @return el puntaje total.
     */
    //public int calcularPuntajeTotal() { }

    /**
     *Muestra el puntaje obtenido. 
     */
    /*public void mostrarPuntaje() {
        int puntaje = calcularPuntajeTotal();
        System.out.println("Puntaje total de la mano: " + puntaje);
    }*/
    
    /**
     * Devuelve la cantidad de cartas en la mano.
     * 
     * @return la cantidad de cartas.
     */
    public int cantidadCartas() {
        return cantidadCartas;
    }
    
   /*  public jugarRonda() {	} */
    
    /*
    
    preCondicion: ingresar un vector de String con las cartas a Descartar y cantDescarte tiene que ser un numero mayor a 0
    postCondicion: Saca del vector cartas, las cartas que estan en el vector descartes
     */
    public void descartar(String[] descartes, int cantDescartes) {
        int posicionCarta;

        for(int i = 1; i < cantDescartes; i ++) {
            posicionCarta = Integer.parseInt(descartes[i]);
            descartarCarta(posicionCarta);
        }
    }

    /*
     
    preCondicion:posicionCarta tiene que ser un numero >= 0 y ser una posicion valida,
    postCondicion: elimina la carta del vector cartas que esta en la posicion indicada*/
    private void descartarCarta(int posicionCarta) {
        if (posicionCarta < 0 || posicionCarta  > MAX_CARTAS - 1) {
            System.out.println("Índice inválido: " + posicionCarta + " (cartas en mano: " + cantidadCartas + ")");
            return;
        }

        if(posicionCarta == cantidadCartas - 1) {
            cantidadCartas --;}
        else {
            cartas[posicionCarta] = cartas[cantidadCartas - 1];
            cantidadCartas --;}}
    
    //saca el comodin de modo uso
    	public void noUsarJoker(String[] jokersAEliminar, int cantidad) {
    		String nombre;
    		boolean inputValido;

    		for(int i = 0; i < cantidad; i++) {
    			nombre = jokersAEliminar[i];
    			inputValido = Joker.esValido(nombre);

    			if(jokersJugando == 0) {
    				throw new IllegalArgumentException("No tenes ningun comodin en uso.");
    			}
    			else if(!inputValido) {
    				throw new IllegalArgumentException("El nombre no es valido.");
    			}
    			else {
    				sacar(nombre);
    			}
    		}
    	}

    //saca el comodin del vector uso
    private void sacar(String nombreComodin) {
        int i = 0;
        boolean eliminado = false;

        while(!eliminado && i < jokersJugando) {
            if (jokersUsados[i].nombre().equals(nombreComodin)) {
                eliminarJoker(i);
                eliminado = true;
            }
            i++;
        }
    }

    /*preCndicion: ingresar una posicion valida a eliminar
     
	elimina el comodin del vector uso*/
    private void eliminarJoker(int posicion) {
    	if(jokersJugando == 1 || posicion == jokersJugando - 1) {
    		jokersJugando --;
        }
    	else {
    		jokersUsados[posicion] = jokersUsados[jokersJugando - 1];
    		jokersJugando --;
        }
    }

}

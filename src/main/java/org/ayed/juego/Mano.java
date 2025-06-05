package org.ayed.juego;

public class Mano {
    private Carta[] cartas = new Carta[5];
    private int cantidadCartas = 0;
    private int puntajeTotal;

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
            suma += cartas[i].obtenerPuntajeCarta();
        }
        return suma;
    }

    /**
     * Calcula el puntaje total de la mano.
     * 
     * @return el puntaje total.
     */
    public int calcularPuntajeTotal() {
        
    }

    /**
     *Muestra el puntaje obtenido. 
     */
    public void mostrarPuntaje() {
        int puntaje = calcularPuntajeTotal();
        System.out.println("Puntaje total de la mano: " + puntaje);
    }
    
    /**
     * Devuelve la cantidad de cartas en la mano.
     * 
     * @return la cantidad de cartas.
     */
    public int cantidadCartas() {
        return cantidadCartas;
    }
    
    public jugarRonda() {
    	
    }
    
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
    postCondicion: elimina la carta del vector cartas que esta en la posicion indicada*/,
    private void descartarCarta(int posicionCarta) {
        if (posicionCarta < 0 || posicionCarta  > MAX_CARTAS - 1) {
            System.out.println("Índice inválido: " + posicionCarta + " (cartas en mano: " + cantCartas + ")");
            return;
        }

        if(posicionCarta == cantCartas - 1) {
            cantCartas --;}
        else {
            cartas[posicionCarta] = cartas[cantCartas - 1];
            cantCartas --;}}
    
    //saca el comodin de modo uso
    	public void noUsarComodin(String[] comodines, int cantidad) {
    		String nombre;
    		boolean inputValido;

    		for(int i = 0; i < cantidad; i++) {
    			nombre = comodines[i];
    			inputValido = esComodinValido(nombre);

    			if(comodinesJugando == 0) {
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

        while(!eliminado && i < comodinesJugando) {
            if (comodinesUsados[i].nombre().equals(nombreComodin)) {
                eliminarComodin(i);
                eliminado = true;
            }

            i++;
        }
    }

    /*preCndicion: ingresar una posicion valida a eliminar
     
	elimina el comodin del vector uso*/
    private void eliminarComodin(int posicion) {
    	if(comodinesJugando == 1 || posicion == comodinesJugando - 1) {
    		comodinesJugando --;}
    	else {
    		comodinesUsados[posicion] = comodinesUsados[comodinesJugando - 1];
    		comodinesJugando --;}}

}

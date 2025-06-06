package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class Mano {
    private static final int MAX_cartasJugadas_JUGADA = 5;
	private static final int MAX_cartasJugadas = 10;
    private static final int JOKERS = 10;
	private static final int JOKERS_USADOS = 5;
	
    private Carta[] cartasMano;
    private Carta[] cartasJugadas;
    private int cantCartasJugadas = 0;
    private Joker[] jokers;
	private Joker[] jokersUsados;
	private int jokersJugando;
    private NumeroGrande puntajeTotal;
    private NumeroGrande dinero;


    /*
     * Constructor Mano
     * @param se pasa un vector de 9 cartas correspondiente a la mano
     */
    public Mano(Carta[] cartasMano){
        this.cartasMano = cartasMano;
        this.cartasJugadas = new Carta[5];
        this.cantCartasJugadas = 0;
        this.jokers = Joker.inicializarJokers();
        this.jokersUsados = new Joker[5];
        this.jokersJugando = 0;
        this.puntajeTotal = new NumeroGrande("0");
    }

    /**
     * Agrega carta a la mano.
     * 
     * @param carta Carta que se va a agregar.
     */
    public void agregarCarta(Carta carta) {
        if (cantCartasJugadas < 5) {
            cartasJugadas[cantCartasJugadas++] = carta;
        } else {
            System.out.println("Ya hay 5 cartasJugadas en la mano.");
        }
    }

    /**
     * Suma el valor de las cartasJugadas en la mano.
     * 
     * @return el total del puntaje de las cartasJugadas.
     */
    public int calcularValorcartasJugadas() {
        int suma = 0;
        for (int i = 0; i < cantCartasJugadas; i++) {
            suma += cartasJugadas[i].puntaje();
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
     * Devuelve la cantidad de cartasJugadas en la mano.
     * 
     * @return la cantidad de cartasJugadas.
     */
    public int cantCartasJugadas() {
        return cantCartasJugadas;
    }
    
   /*  public jugarRonda() {	} */
    
    /*
    
    preCondicion: ingresar un vector de String con las cartasJugadas a Descartar y cantDescarte tiene que ser un numero mayor a 0
    postCondicion: Saca del vector cartasJugadas, las cartasJugadas que estan en el vector descartes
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
    postCondicion: elimina la carta del vector cartasJugadas que esta en la posicion indicada*/
    private void descartarCarta(int posicionCarta) {
        if (posicionCarta < 0 || posicionCarta  > MAX_cartasJugadas - 1) {
            System.out.println("Índice inválido: " + posicionCarta + " (cartasJugadas en mano: " + cantCartasJugadas + ")");
            return;
        }

        if(posicionCarta == cantCartasJugadas - 1) {
            cantCartasJugadas --;}
        else {
            cartasJugadas[posicionCarta] = cartasJugadas[cantCartasJugadas - 1];
            cantCartasJugadas --;
        }
    }


    /**
	 * @param vector con el nombre de los jokers a usar y la cantidad, ingresar comodines validos y no mas de 5
     * 
     *  postCondicion: pone esos comodines en el vector de uso
	 **/ 
	public void usarJoker(String[] jokersAUsar, int cantidad) {
		String nombre;
		boolean inputValido;
		boolean yaUsado;
		for(int i= 0; i <cantidad; i ++) {
			nombre = jokersAUsar[i];
			inputValido = Joker.esValido(nombre);
			yaUsado = jokerEnUso(nombre);
			
			if(jokersJugando == 5) {
				throw new IllegalArgumentException("Podes tener como maximo 5 jokers en uso. Saca uno para agregar otro.");
			}
			else if(!inputValido) {
				throw new IllegalArgumentException("El nombre no es valido.");
			}
			else if(yaUsado) {
				throw new IllegalArgumentException("El joker ya esta en uso.");
			}
			
			Joker jokerPedido = buscarJoker(nombre);
			jokersUsados [jokersJugando] = jokerPedido;
			jokersJugando ++;
		}
	}
    
    /*
	 * @param nombre:  ingresar un comodin valido
	 * postCondicion: devuelve el comodin buscado
     */
	private Joker buscarJoker(String nombre) {
		int i = 0;
		boolean encontrado = false;
		Joker jokerBuscado = null;
		
		while(!encontrado && i < JOKERS) {
			if(jokers[i].nombre().equals(nombre)) {
				jokerBuscado = jokers[i];
				encontrado = true;
			}
			i++;
		}
	return jokerBuscado;
	}

    /*
	 * devuelve si el comodin esta en uso
	 */
	private boolean jokerEnUso(String nombre) {
        boolean enUso = false;
        for(int i = 0; i < jokersJugando && !enUso; i ++) {
            if(jokersUsados[i].nombre().equals(nombre)) {
                enUso = true;
            }
        }
        return enUso;
    }    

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

    /*
     * @param posicion  ingresar una posicion valida a eliminar
     * elimina el comodin del vector uso en dicha posicion
     */
    private void eliminarJoker(int posicion) {
    	if(jokersJugando == 1 || posicion == jokersJugando - 1) {
    		jokersJugando --;
        }
    	else {
    		jokersUsados[posicion] = jokersUsados[jokersJugando - 1];
    		jokersJugando --;
        }
    }


    //muestra todos los comodines disponibles
	public void mostrarJokers( ) {
		System.out.println("Jokers disponibles: ");
		System.out.print("{  ");
		String nombre;
		int valor;
		for(int i = 0; i < JOKERS; i++) {
			nombre = jokers[i].nombre();
			valor = jokers[i].valor();
			System.out.print("  "+ nombre +": valor = " + valor +"  ");
		}
		System.out.print("} ");
	}
	
	//muestra los comodines en uso
	public void mostrarJokersUsados( ) {
		System.out.println("Jokers en uso: ");
		System.out.print("{  ");
		String nombre;
		int valor;
		for(int i = 0; i < jokersJugando; i++) {
			nombre = jokersUsados[i].nombre();
			valor = jokersUsados[i].valor();
			System.out.print(nombre +": valor:" + valor +"  ");
		}
		System.out.println("}");
	}

    /**
     * @return  la cantidad de puntos de los comodines en uso
     * 
	 **/
	public NumeroGrande puntajeJokers() {
		int puntos = 0;
		for(int i = 0; i < jokersJugando; i ++) {
			puntos += jokersUsados[i].valor();
		}
		NumeroGrande puntaje = new NumeroGrande(String.valueOf(puntos));
		return puntaje;
	}		


    /*preCondicion: ingresar una ganancia positiva
	 *postCondicion:incrmenta el dinero con la ganancia pasada 
	 * */
	public void incrementarDinero(NumeroGrande ganancia) {
		NumeroGrande total = dinero.sumar(ganancia);
		dinero = total;
	}
	
	//muestra el dinero
	public void mostrarDinero() {
		System.out.print("Tu dinero es:");
		dinero.mostrar(); // hay que implementar mostrar en NumeroGrande
	}
}



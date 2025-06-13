package org.ayed.juego;

import java.util.Scanner;
import org.ayed.juego.ManejoArchivo;
import org.ayed.juego.Trampa;

public class Menu{
    private int numeroAleatorio;
    private Mazo mazo;
    private int [][] grafoSinergia;
    private Mano mano;
	private String nombre;
	private int ronda;
   // private NumeroGrande puntajeObjetivo;
	private boolean perdio;
    private final Scanner scanner;


    public Menu(){
        this.numeroAleatorio = (int)(Math.random() * 6);
        this.mazo = new Mazo();
        this.grafoSinergia = mazo.sinergiaEntreCartas(numeroAleatorio);
        this.mano = new Mano(mazo.repartirMano());
        this.nombre = null;
        this.ronda = 0;
        //this.puntajeObjetivo = new NumeroGrande("250");
        this.perdio = false;
        this.scanner = new Scanner(System.in);

        
    }

	public void menuMain() { 
        int opcion;
        do {
            System.out.println("\n--- MENÚ BALATRO ---");
            System.out.println("1. Mostrar la tabla de clasificación.");
            System.out.println("2. Jugar partida.");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("CLasificacion");//mostrarClasificacion();
                    break;

                case 2:
                    System.out.println("Ingrese su nombre:");
                    nombre = scanner.nextLine();
                    while (ronda < 3 || !perdio) {
                    	menuMano();
                    }
                    
                   // guardarClasificacion(nombre, );
                    break;

                case 0:
                    System.out.println("Saliendo del juego.");
                    scanner.close();
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        
	}
	
	/**
	 * 
	 */
	public void menuMano() {
		int opcion;
		int cantmanos;
        do {
            System.out.println("\n--- MENÚ Ronda ---");
            System.out.println("1. Agregar una carta.");
            System.out.println("2. Quitar una carta.");
            System.out.println("3. Agregar un comodín.");
            System.out.println("4. Quitar un comodín.");
            System.out.println("5. Jugar la mano.");
            System.out.println("6. Hacer trampa por Greedy.");
            System.out.println("7. Hacer trampa por Fuerza bruta.");
            System.out.println("8. Hacer trampa por generativo.");
            System.out.print("Elija una opción: ");
            mano.mostrarCartasMano();
            mano.mostrarCartasJugando();
            mano.mostrarJokers();
            mano.mostrarJokersUsados();
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
        		case 1:
                    System.out.println("Ingresa el numero de la carta a agregar: 0,6,5 (ejemplo)");
                    String entrada = scanner.nextLine();
                    String[] cartasAgregar = entrada.split(",");
                    for (String parte : cartasAgregar) {
                        int numero = Integer.parseInt(parte.trim());
                        Carta cartaAAgregar = mano.obtenerCarta(numero);
                        mano.agregarCarta(cartaAAgregar);
                    }
        			break;
        		
        		case 2:
        			System.out.println("Ingresa las posiciones de las cartas a descartar (separadas por coma, ej: 0,1,4): ");
                    entrada = scanner.nextLine();
                    String[] descartes = entrada.split(",");
                    mano.descartar(descartes, descartes.length);
        			break;
        		
        		case 3:
        			System.out.println("Ingresa los nombres de los jokers a usar, separados por coma (ej: J1,J2): "); // Consumir el salto de línea pendiente
                    entrada = scanner.nextLine();          // Leer toda la línea
                    String[] jokersAUsar = entrada.split(",");   // Separar por coma
                    int cantidad = jokersAUsar.length;
                    mano.usarJoker(jokersAUsar, cantidad);
        		break;
        		
        		case 4:
        			System.out.println("Ingresa los nombres de los jokers a descartar, separados por coma (ej: J1,J2): "); // Consumir el salto de línea pendiente
                    entrada = scanner.nextLine();          // Leer toda la línea
                    String[] jokersADescartar = entrada.split(",");   // Separar por coma
                    cantidad = jokersADescartar.length;
                    mano.noUsarJoker(jokersADescartar, cantidad);
        			break;
        		
        		case 5:
        		    ronda += 1;	
                    mano.mostrarPuntajeTotal();
                    mano.mostrarDinero();
                    mano.mostrarJokersUsados();
                    mano.mostrarCartasJugando();
        			break;
        			
        		/*case 6:
        			trampaGreedy;
        			break;
        		*/
        		case 7:
                    Trampa trampa = new Trampa();
                    Carta[] cartasTrampa = trampa.mejorManoFuerzaBruta(mano.cartasEnMano());
                    mano.setterCartasTrampa(cartasTrampa);
                    mano.mostrarCartasJugando();
        			break;
        		
        		/*case 8:
        			System.out.println("Ingrese la cantida de manos que quiere hacer competir para obtener la mejor:");
        			cantmanos = scanner.nextInt();
        			trampaAlgoritmoGenerativo(cantmanos);
        			break;
        		*/
        		default:
        			System.out.println("Opción no válida.");
        			
            } 
        }while (opcion != 0);
	}

   /*  public void mostrarCartas(Carta[] cartas){
        System.out.println("[");
        for (int i = 0; i < cartas.length ; i++) {
            System.out.println(cartas[i].numero() +" " + cartas[i].palo() + "\t" );
        }
        System.out.println("]");
    }*/

	/*public boolean perdio(int puntajeRonda, int ronda) {
		boolean perdio = false;
		if (ronda == 1 && puntajeRonda < 250) {
			perdio = true;
		} else if (ronda == 2 && puntajeRonda < 350) {
			perdio = true;
		} else if (puntajeRonda < 500) {
			perdio = true;
		}
	} */

    /*/public boolean perdio() {
        int puntajeObjetivoAlcanzado = puntajeObjetivo.comparar(mano.calcularPuntajeTotal());
        if(puntajeObjetivoAlcanzado <= 0)
            return false;
        else
            return true;    
    }   */             
}
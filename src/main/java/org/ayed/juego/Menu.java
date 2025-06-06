package org.ayed.juego;

import java.util.Scanner;
import org.ayed.juego.ManejoArchivo;

public class Menu{
	public void menuMain() {
        Scanner scanner = new Scanner(System.in);
        Mazo mazo = new Mazo();
        mazo.mezclar();
        Mano mano = new Mano(mazo.repartirMano());
        int numeroAleatorio = (int)(Math.random() * 6); 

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
                    mostrarClasificacion();
                    break;

                case 2:
                    System.out.println("Ingrese su nombre:");
                    nombre = scanner.nextLine;
                    while (ronda < 3 || !perdio) {
                    	menuMano();
                    }
                    
                    guardarClasificacion(nombre, );
                    break;

                case 0:
                    System.out.println("Saliendo del juego.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
	}
	
	public void menuMano() {
		int opcion;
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
            opcion = scanner.nextInt();
            
            switch (opcion) {
        		case 1:
        			agregarCarta;
        			break;
        		
        		case 2:
        			quitarCarta;
        			break;
        		
        		case 3:
        			agregarJoker;
        			break;
        		
        		case 4:
        			quitarJoker;
        			break;
        		
        		case 5:
        			jugarRonda;
        			break;
        			
        		case 6:
        			trampaGreedy;
        			break;
        		
        		case 7:
        			trampaFuerzaBruta;
        			break;
        	
        		case 8:
        			trampaGenerativa;
        			break;
        		
        		default:
        			System.out.println("Opción no válida.");
        			
            } while (opcion != 0);
        }
	}
	
	public boolean perdio(int puntajeRonda, int ronda) {
		boolean perdio = false;
		if (ronda == 1 && puntajeRonda < 250) {
			perdio = true;
		} else if (ronda == 2 && puntajeRonda < 350) {
			perdio = true;
		} else if (puntajeRonda < 500) {
			perdio = true;
		}
	}
}
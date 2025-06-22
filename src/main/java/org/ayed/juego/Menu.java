package org.ayed.juego;

import java.util.Random;
import java.util.Scanner;

import org.ayed.complejidad.MedidorEspacial;
import org.ayed.juego.ManejoArchivo;
import org.ayed.juego.Trampa;
import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.complejidad.MedidorTiempo;
import org.ayed.complejidad.MedidorEspacial;
import org.ayed.complejidad.ArchivoComplejidad;


import static org.ayed.juego.ManejoArchivo.guardarClasificacion;
import static org.ayed.juego.ManejoArchivo.guardarResultadoRonda;

public class Menu {

    private int numeroAleatorio;
    private Mazo mazo;
    private int[][] grafoSinergia;
    private Mano mano;
    private String nombre;
    private int ronda;
    private NumeroGrande puntajeObtenido;
    private NumeroGrande puntajeFinal;
    private NumeroGrande puntajeObjetivo;
    private boolean perdio;
    private final Scanner scanner;

    /**
     * Constructor que inicializa los atributos del menú y reparte la mano.
     */
    public Menu() {
        this.numeroAleatorio = (int) (Math.random() * 6);
        System.out.println("numero aleatorio = " + numeroAleatorio);
        this.mazo = new Mazo();
        this.grafoSinergia = mazo.sinergiaEntreCartas(numeroAleatorio);
        this.mano = new Mano(mazo.repartir(10));
        this.nombre = null;
        this.ronda = 1;
        this.puntajeObtenido = new NumeroGrande();
        this.puntajeFinal = new NumeroGrande();
        this.puntajeObjetivo = new NumeroGrande("84");
        this.perdio = false;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Método principal que muestra el menú y gestiona la interacción con el usuario.
     */
    public void menuMain() {
        int opcion;
        boolean guardo = false;
        do {
            System.out.println("\n--- MENÚ BALATRO ---");
            System.out.println("1. Mostrar la tabla de clasificación.");
            System.out.println("2. Jugar partida.");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir salto de línea pendiente

            switch (opcion) {
                case 1:
                    System.out.println("Clasificación");
                    ManejoArchivo.mostrarClasificacion();
                    break;

                case 2:
                    System.out.println("Ingrese su nombre:");
                    nombre = scanner.nextLine();
                    while (ronda <= 3 && !perdio) {
                        menuMano();
                    }
                    if (perdio == true) {
                        System.out.println("\nHa perdido el juego");
                    }
                    else{
                        System.out.println("\nHa ganado el juego");
                    }

                    if((guardo == false & perdio == true) || (guardo == false & ronda > 3)){
                        ManejoArchivo.guardarClasificacion(nombre, puntajeFinal, ronda, perdio);
                        guardo = true;
                    }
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
     * Menú para manejar las opciones de la mano.
     */
    public void menuMano() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ de la Ronda " + ronda + " ---");
            System.out.println("PUNTAJE A SUPERAR = " + puntajeObjetivo);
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
            mano.calcularPuntajeTotal();
            mano.mostrarPuntajeTotal();
            mano.setterPuntajeTotal(new NumeroGrande("0"));
            mano.mostrarCartasJugando();
            mano.mostrarJokers();
            mano.mostrarJokersUsados();

            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir salto de línea pendiente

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
                    System.out.println("Ingresa los nombres de los jokers a usar, separados por coma (ej: Balloon,Bloodstone): ");
                    entrada = scanner.nextLine();
                    String[] jokersAUsar = entrada.split(",");
                    int cantidad = jokersAUsar.length;
                    mano.usarJoker(jokersAUsar, cantidad);
                    break;

                case 4:
                    System.out.println("Ingresa los nombres de los jokers a descartar, separados por coma (ej: Balloon,Bloodstone): ");
                    entrada = scanner.nextLine();
                    String[] jokersADescartar = entrada.split(",");
                    cantidad = jokersADescartar.length;
                    mano.noUsarJoker(jokersADescartar, cantidad);
                    break;

                case 5:
                    mano.mostrarCartasJugando();
                    mano.mostrarJokersUsados();
                    puntajeObtenido = mano.calcularPuntajeTotal();
                    puntajeFinal = puntajeFinal.sumar(puntajeObtenido);
                    // Falta imprimir la sinergias entre cada una de las cartas.
                    mano.mostrarSinergia(numeroAleatorio);
                    System.out.println("El puntaje Final es: " + puntajeFinal);
                    mano.mostrarPuntajeTotal();
                    if (puntajeObtenido.comparar(puntajeObjetivo) >= 0){
                        NumeroGrande puntajeSumar = new NumeroGrande("50");
                        puntajeObjetivo = puntajeObjetivo.sumar(puntajeSumar); // 250 + 50
                        if (ronda < 3){
                            puntajeObtenido = new NumeroGrande("0");
                            mano.setterPuntajeTotal(new NumeroGrande("0"));
                        }
                        else{
                            guardarResultadoRonda(nombre, ronda, mano.puntajeCartas(), mano.puntajeJokers(), puntajeFinal);
                        }
                        ronda += 1;
                        Carta[] cartasNuevas = mazo.repartir(mano.cantCartasJugando());
                        removerCarta(cartasNuevas);
                    }
                    else{
                        perdio = true;
                        guardarResultadoRonda(nombre, ronda, mano.puntajeCartas(), mano.puntajeJokers(), puntajeFinal);
                    }
                    return; // Termina el menú de mano para volver al menú principal

                case 6:
                    MedidorEspacial.iniciarMedicion();
                    long tiempoInicioGreedy = System.nanoTime();

                    Carta[] cartasGreedy = Trampa.mejorManoGreedy(mano.cartasEnMano(), grafoSinergia, mazo);
                    mano.setterCartasTrampa(cartasGreedy);
                    mano.mostrarCartasJugando();
                    long tiempoFinGreedy = System.nanoTime();
                    MedidorEspacial.finalizarMedicion("Greedy");

                    double tiempoMsGreedy = (tiempoFinGreedy - tiempoInicioGreedy) / 1_000_000.0;
                    MedidorTiempo.registrar("Greedy", tiempoMsGreedy);
                    break;

                case 7:
                    MedidorEspacial.iniciarMedicion();
                    long tiempoInicioFB = System.nanoTime();

                    Carta[] cartasFuerzaBruta = Trampa.mejorManoFuerzaBruta(mano.cartasEnMano(), grafoSinergia, mazo);
                    mano.setterCartasTrampa(cartasFuerzaBruta);
                    mano.mostrarCartasJugando();
                    long tiempoFinFB = System.nanoTime();
                    MedidorEspacial.finalizarMedicion("Fuerza Bruta");

                    double tiempoMsFB = (tiempoFinFB - tiempoInicioFB) / 1_000_000.0;
                    MedidorTiempo.registrar("Fuerza Bruta", tiempoMsFB);
                    break;

                case 8:
                    MedidorEspacial.iniciarMedicion();
                    long tiempoInicioGen = System.nanoTime();

                    Mazo mazoTrampa = new Mazo();
                    Mano manoTrampa = new Mano(mazoTrampa.repartir(10));

                    manoTrampa.setterCartasTrampa(
                            Trampa.seleccionarCartasAleatorias(manoTrampa.cartasEnMano(), 5, new Random())
                    );
                    manoTrampa.setterPuntajeTotal(new NumeroGrande("0"));

                    // Reemplazar referencias principales
                    this.mazo = mazoTrampa;
                    this.grafoSinergia = mazo.sinergiaEntreCartas(numeroAleatorio);
                    this.mano = manoTrampa;

                    System.out.println("Cartas en mano con trampa generativa");
                    mano.mostrarCartasMano();
                    mazo.mostrarCartas();

                    long tiempoFinGen = System.nanoTime();
                    MedidorEspacial.finalizarMedicion("Algoritmo Generativo");

                    double tiempoMsGen = (tiempoFinGen - tiempoInicioGen) / 1_000_000.0;
                    MedidorTiempo.registrar("Algoritmo Generativo", tiempoMsGen);
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (true);
    }

    public void removerCarta(Carta[] nuevasCartas) {
        int cartasReemplazadas = 0;
        for (int i = 0; i <= 9; i++) { // Recorre las cartas de las mano
            for (int j = 0; j < mano.cantCartasJugando(); j++) {
                //System.out.println("j = " + j);
                if (mano.obtenerCarta(i).mismaCarta(mano.obtenerCartaJugando(j))) {
                    mano.modificarCarta(nuevasCartas[cartasReemplazadas], i);
                    cartasReemplazadas++;
                    mano.removerCarta(mano.obtenerCartaJugando(j));
                }
            }
        }
    }
}
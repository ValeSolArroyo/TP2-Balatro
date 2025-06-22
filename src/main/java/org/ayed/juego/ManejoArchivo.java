package org.ayed.juego;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
//import java.util.List;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;

public class ManejoArchivo {

    /**
     * Guarda una línea con el resultado de la partida en el archivo clasificacion.csv.
     *
     * @param nombreJugador     Nombre del jugador.
     * @param puntajeFinal      Puntaje total obtenido.
     * @param rondaAlcanzada    Ronda que alcanzó el jugador, de 1 a 3.
     */
    public static void guardarClasificacion(String nombreJugador, NumeroGrande puntajeFinal, int rondaAlcanzada, boolean perdio) {
        LocalDateTime ahora = LocalDateTime.now();
        String fechaHora = ahora.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        // Convertir el NumeroGrande a String y luego a int para guardar como número
        int puntajeInt;
        try {
            puntajeInt = Integer.parseInt(puntajeFinal.toString());
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir puntaje a entero: " + e.getMessage());
            puntajeInt = 0; // fallback o manejo de error
        }

        String resultado;
        if (perdio == false) {
            resultado = "Gano";
            rondaAlcanzada = rondaAlcanzada - 1;
        }
        else{ // C1: R1 y perdiste (R = 1). C2: R2 y perdiste (R = 2). C3: R3 y perdiste (R = 3)
            resultado = "Perdio";
        }
        String fila = fechaHora + "," + nombreJugador + "," + puntajeInt + "," + rondaAlcanzada + "," + resultado;


        try (FileWriter fw = new FileWriter("clasificacion.csv", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(fila);

        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }


    /**
     * Guarda una línea con el resultado de la ronda en el archivo resultados.csv.
     *
     * @param nombreJugador     Nombre del jugador.
     * @param ronda            Ronda que alcanzó el jugador, de 1 a 3.
     * @param valorCartas       Valor de las cartas de la ronda.
     * @param valorJokers       Valor de los jokers de la ronda.
     * @param puntaje           Puntaje de la ronda.
     */
    public static void guardarResultadoRonda(String nombreJugador, int ronda, NumeroGrande valorCartas, NumeroGrande valorJokers, NumeroGrande puntaje) {
        // Saber y setear la hora en que se jugó.
        LocalDateTime ahora = LocalDateTime.now();
        String fechaHora = ahora.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String fila = fechaHora + "," + nombreJugador + "," + ronda + "," + valorCartas + "," + valorJokers + "," + puntaje;

        try (FileWriter fw = new FileWriter("resultados.csv", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(fila);


        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }


    /**
     * Carga todas las filas del archivo clasificacion.csv y las devuelve como una lista de strings, que luego se muestra por consola.
     *
     * @return La tabla de clasificaciones.
     */
    public static Lista<String[]> mostrarClasificacion() {
        Lista<String[]> clasificacion = new Lista<>();

        try (BufferedReader br = new BufferedReader(new FileReader("clasificacion.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length >= 5) {
                    clasificacion.agregar(partes);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return new Lista<>();
        }

        ordenarPorPuntaje(clasificacion);

        System.out.printf("%-20s %-15s %-10s %-10s %-10s\n", "Fecha y hora", "Jugador", "Puntaje", "Ronda", "Resultado");
        System.out.println("-----------------------------------------------------------------------");

        for (int i = 0; i < clasificacion.tamanio(); i++) {
            String[] fila = clasificacion.dato(i);
            System.out.printf("%-20s %-15s %-10s %-10s %-10s\n", fila[0], fila[1], fila[2], fila[3], fila[4]);
        }

        return clasificacion;
    }

    /**
     * Ordena la lista de clasificaciones de mayor a menor puntaje usando bubble sort.
     *
     * @param lista Lista de String[] donde el índice 2 es el puntaje a ordenar.
     */
    public static void ordenarPorPuntaje(Lista<String[]> lista) {
        int n = lista.tamanio();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int puntaje1 = Integer.parseInt(lista.dato(j)[2]);
                int puntaje2 = Integer.parseInt(lista.dato(j + 1)[2]);
                if (puntaje1 < puntaje2) {
                    String[] temp = lista.dato(j);
                    lista.modificarDato(lista.dato(j + 1), j);
                    lista.modificarDato(temp, j + 1);
                }
            }
        }
    }

}
package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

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
import java.util.List;

public class ManejoArchivo {

    /**
     * Guarda una línea con el resultado de la partida en el archivo clasificacion.csv.
     *
     * @param nombreJugador     Nombre del jugador.
     * @param puntajeFinal      Puntaje total obtenido.
     * @param rondaAlcanzada    Ronda que alcanzó el jugador, de 1 a 3.
     */
    public static void guardarClasificacion(String nombreJugador, NumeroGrande puntajeFinal, int rondaAlcanzada) {
        // Saber y setear la hora en que se jugó.
        LocalDateTime ahora = LocalDateTime.now();
        String fechaHora = ahora.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String fila = fechaHora + "," + nombreJugador + "," + puntajeFinal + "," + rondaAlcanzada;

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
    // Falta implementarlo bien para que funcione correctamente en el Balatro
    public static void guardarResultadoRonda(String nombreJugador, int ronda, int valorCartas, int valorJokers, int puntaje) {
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
    public static List<String> mostrarClasificacion() {
        List<String> clasificacion = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("clasificacion.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                clasificacion.add(linea);
                System.out.println(linea);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Archivo 'clasificacion.csv' no se pudo encontrar. Se creará cuando se guarde una partida.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return clasificacion;
    }
}
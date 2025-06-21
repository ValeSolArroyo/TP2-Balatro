package org.ayed.complejidad;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ArchivoComplejidad {
    private static final String ARCHIVO = "resultados_complejidad.csv";

    static {
        // Creación del archivo si no existe y agregar encabezado
        try {
            boolean archivoExiste = new File(ARCHIVO).exists();
            if (!archivoExiste) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO, true))) {
                    writer.println("fecha_hora,algoritmo,tiempo_ms,memoria_usada_bytes,memoria_total_bytes");
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo inicializar el archivo de resultados: " + e.getMessage());
        }
    }

    /**
     * Escribe una línea en el archivo CSV con los datos de complejidad temporal y espacial.
     *
     * @param algoritmo    	Nombre del algoritmo utilizado.
     * @param tiempoMs     	Tiempo de ejecución, en milisegundos, -1 si no aplica.
     * @param memoriaUsada 	Cantidad de memoria usada, en bytes, -1 si no aplica.
     * @param memoriaTotal 	Memoria total asignada al programa, en bytes, -1 si no aplica.
     */
    public static void registrarResultado(String algoritmo, double tiempoMs, long memoriaUsada, long memoriaTotal) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO, true))) {
            String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.printf("%s,%s,%.3f,%d,%d%n", fechaHora, algoritmo, tiempoMs, memoriaUsada, memoriaTotal);
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo de resultados: " + e.getMessage());
        }
    }
}
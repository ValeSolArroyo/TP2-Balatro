package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.tda.vector.VectorEstatico;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GuardarJuego {

    public static void guardar(VectorEstatico<NumeroGrande> cartas, VectorEstatico<NumeroGrande> jokers,
            NumeroGrande puntaje) {
        try {
            FileWriter writer = new FileWriter("resultados_balatro.csv", true);
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String fecha = dtf.format(LocalDateTime.now());

            // Concatenar cartas en un string separado por "-"
            String cartasString = "";
            for (int i = 0; i < cartas.tamanio(); i++) {
                cartasString += cartas.dato(i);
                if (i < cartas.tamanio() - 1) {
                    cartasString += "-";
                }
            }

            // Concatenar jokers en un string separado por "-"
            String jokersString = "";
            for (int i = 0; i < jokers.tamanio(); i++) {
                jokersString += jokers.dato(i);
                if (i < jokers.tamanio() - 1) {
                    jokersString += "-";
                }
            }

            // Guardar en CSV
            writer.write(fecha + "," + cartasString + "," + jokersString + "," + puntaje + "\n");
            writer.close();
            System.out.println("Resultado guardado en resultados_balatro.csv");

        } catch (IOException e) {
            System.out.println("Error al guardar en CSV: " + e.getMessage());
        }
    }
}

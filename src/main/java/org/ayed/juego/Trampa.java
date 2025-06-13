package org.ayed.juego;

public class Trampa {
    private static Carta[] mejorManoGlobal;
    private static int mejorPuntajeGlobal;

    public static Carta[] mejorManoFuerzaBruta(Carta[] cartasMano) {
        if (cartasMano == null || cartasMano.length != 10) {
            throw new IllegalArgumentException("Se requieren exactamente 10 cartas.");
        }

        mejorManoGlobal = new Carta[5];
        mejorPuntajeGlobal = -1;

        boolean[] usados = new boolean[cartasMano.length];
        Carta[] combinacionActual = new Carta[5];

        backtrack(cartasMano, 5, 0, usados, combinacionActual);

        return mejorManoGlobal;
    }

    private static void backtrack(Carta[] cartas, int k, int nivel, boolean[] usados, Carta[] combinacionActual) {
        if (nivel == k) {
            int puntaje = puntajeMano(combinacionActual);
            if (puntaje > mejorPuntajeGlobal) {
                mejorPuntajeGlobal = puntaje;
                System.arraycopy(combinacionActual, 0, mejorManoGlobal, 0, k);
            }
            return;
        }

        for (int i = 0; i < cartas.length; i++) {
            if (!usados[i]) {
                usados[i] = true;
                combinacionActual[nivel] = cartas[i];
                backtrack(cartas, k, nivel + 1, usados, combinacionActual);
                usados[i] = false;
            }
        }
    }

    private static int puntajeMano(Carta[] mano) {
        int suma = 0;
        for (Carta carta : mano) {
            suma += carta.puntaje();
        }
        return suma;
    }
} 

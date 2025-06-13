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
    
    // Algoritmo generativo
    public Mano tramapaAlgoritmoGenerativo(int cantidadManos) {
        Carta[] cartasDisponibles = mano.cartasEnMano(); // las 10 cartas iniciales
        Random rnd = new Random();
        Mano mejorMano = null;
        NumeroGrande mejorPuntaje = new NumeroGrande("0");

        for (int i = 0; i < cantidadManos; i++) {
            // Seleccionar 5 cartas aleatorias sin repetición
            Carta[] manoAleatoria = seleccionarCartasAleatorias(cartasDisponibles, 5, rnd);

            // Crear objeto Mano con esas cartas
            Mano manoTemporal = new Mano(manoAleatoria);

            // Calcular puntaje de esa mano
            NumeroGrande puntaje = manoTemporal.calcularPuntajeTotal();

            // Verificar si es mejor que la mejor actual
            if (puntaje.comparar(mejorPuntaje) > 0) {
                mejorPuntaje = new NumeroGrande(puntaje.toString());
                mejorMano = manoTemporal;
            }
        }

        return mejorMano;
    }

    // Metodo para seleccionar 5 cartas de forma aleatoria de las 10 disponibles en la mano.
    private Carta[] seleccionarCartasAleatorias(Carta[] cartasDisponibles, int cantidad, Random rnd) {
        Carta[] seleccionadas = new Carta[cantidad];
        boolean[] usadas = new boolean[cartasDisponibles.length];
        int seleccionCount = 0;

        while (seleccionCount < cantidad) {
            int idx = rnd.nextInt(cartasDisponibles.length);
            if (!usadas[idx]) {
                seleccionadas[seleccionCount++] = cartasDisponibles[idx];
                usadas[idx] = true;
            }
        }
        return seleccionadas;
    }

} 

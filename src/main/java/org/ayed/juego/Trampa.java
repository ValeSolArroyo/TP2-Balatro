package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class Trampa {
	private Mano mano;

	public Trampa(Mano mano) {
		this.mano = mano;
	}

	// Fuerza Bruta
	public Carta[] trampaFuerzaBruta(int numeroAleatorio) {
	    Carta[] cartasDisponibles = mano.cartasEnMano();
	    int[] indices = {0, 1, 2, 3, 4};
	    NumeroGrande mejorPuntaje = new NumeroGrande("0");
	    Carta[] mejorCombinacion = new Carta[5];

	    boolean terminado = false;
	    while (!terminado) {
	        // Verificar que todas las cartas seleccionadas sean válidas (no null)
	        boolean combinacionValida = true;
	        for (int i = 0; i < 5 && combinacionValida; i++) {
	            if (cartasDisponibles[indices[i]] == null) {
	                combinacionValida = false;
	            }
	        }

	        if (combinacionValida) {
	            // Limpiar las cartas jugando actuales
	            mano.descartar(new String[] { "0", "1", "2", "3", "4" }, mano.cantCartasJugando());

	            // Agregar la combinación
	            for (int i = 0; i < 5; i++) {
	                mano.agregarCarta(cartasDisponibles[indices[i]]);
	            }

	            // Calcular puntaje
	            NumeroGrande puntaje = mano.calcularPuntajeTotal();

	            // Guardar si es mejor
	            if (puntaje.comparar(mejorPuntaje) > 0) {
	                mejorPuntaje = new NumeroGrande(puntaje.toString());
	                for (int i = 0; i < 5; i++) {
	                    mejorCombinacion[i] = cartasDisponibles[indices[i]];
	                }
	            }
	        }

	        // Generar siguiente combinación
	        int t = 4;
	        while (t >= 0 && indices[t] == 9 - 4 + t) {
	            t--;
	        }

	        terminado = t < 0;

	        if (!terminado) {
	            indices[t]++;
	            for (int j = t + 1; j < 5; j++) {
	                indices[j] = indices[j - 1] + 1;
	            }
	        }
	    }

	    // Aplicar la mejor combinación final
	    mano.descartar(new String[] { "0", "1", "2", "3", "4" }, mano.cantCartasJugando());
	    for (int i = 0; i < 5; i++) {
	        mano.agregarCarta(mejorCombinacion[i]);
	    }

	    return mejorCombinacion;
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

package org.ayed.juego;

import org.ayed.tda.numeroGrande.NumeroGrande;

public class Trampa {
	private Mano mano;

	public Trampa(Mano mano) {
		this.mano = mano;
	}

	public Carta[] trampaFuerzaBruta(int numeroAleatorio) {
		Carta[] cartasDisponibles = mano.cartasEnMano();
		int[] indices = new int[5];
		NumeroGrande mejorPuntaje = new NumeroGrande("0");
		Carta[] mejorCombinacion = new Carta[5];

		// Generar todas las combinaciones posibles de 5 cartas entre las 9
		for (int i = 0; i < 5; i++)
			indices[i] = i;

		while (indices[0] <= 5) {
			// Limpiar las cartas jugando actuales
			mano.descartar(new String[] { "0", "1", "2", "3", "4" }, mano.cantCartasJugando());

			// Agregar esta combinación de 5 cartas
			for (int i = 0; i < 5; i++) {
				mano.agregarCarta(cartasDisponibles[indices[i]]);
			}

			// Calcular puntaje para esta combinación
			NumeroGrande puntaje = mano.calcularPuntajeTotal();

			// Ver si es mejor que el actual mejor
			if (puntaje.comparar(mejorPuntaje) > 0) {
				mejorPuntaje = new NumeroGrande(puntaje.toString()); // Guardar copia
				for (int i = 0; i < 5; i++) {
					mejorCombinacion[i] = cartasDisponibles[indices[i]];
				}
			}

			// Generar siguiente combinación de 5 cartas entre 9
			int t = 4;
			while (t >= 0 && indices[t] == 9 - 4 + t) t--;
			if (t < 0) break;
			indices[t]++;
			for (int j = t + 1; j < 5; j++) {
				indices[j] = indices[j - 1] + 1;
			}
		}

		// Aplicar la mejor combinación
		mano.descartar(new String[] { "0", "1", "2", "3", "4" }, mano.cantCartasJugando());
		for (int i = 0; i < 5; i++) {
			mano.agregarCarta(mejorCombinacion[i]);
		}
		
		return mejorCombinacion;
	}
}

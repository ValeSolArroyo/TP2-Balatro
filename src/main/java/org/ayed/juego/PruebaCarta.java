package org.ayed.juego;



public class PruebaCarta {
    public static void main(String[] args) {
        // Crear algunas cartas válidas
        Carta carta1 = new Carta(12, '♥'); // Reina de corazones
        Carta carta2 = new Carta(12, '♦'); // Reina de diamantes
        Carta carta3 = new Carta(10, '♥'); // 10 de corazones
        Carta carta4 = new Carta(7, '♠');  // 7 de picas

        // Probar sinergia entre distintas combinaciones
        System.out.println("Sinergia entre carta1 y carta2: " + carta1.sinergia(carta2, 0));
        System.out.println("Sinergia entre carta1 y carta3: " + carta1.sinergia(carta3, 0));
        System.out.println("Sinergia entre carta1 y carta4: " + carta1.sinergia(carta4, 0));
        System.out.println("Sinergia entre carta3 y carta4: " + carta3.sinergia(carta4, 0));

        // Mostrar detalles de las cartas
        System.out.println("\nDetalles de las cartas:");
        imprimirCarta("Carta 1", carta1);
        imprimirCarta("Carta 2", carta2);
        imprimirCarta("Carta 3", carta3);
        imprimirCarta("Carta 4", carta4);
    }

    private static void imprimirCarta(String nombre, Carta carta) {
        System.out.println(nombre + " - Número: " + carta.numero() + ", Palo: " + carta.palo() + ", Valor: " + carta.puntaje());
    }
}
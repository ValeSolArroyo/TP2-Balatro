package org.ayed.juego;

public class Carta {
    private static final char CORAZON = '♥';
	private static final char DIAMANTE = '♦';
	private static final char TREBOL = '♣';
	private static final char PICA = '♠';

    private int puntaje;
    private int numero;
    private char palo;

    
	public Carta(int numero, char palo) {
		boolean valida = cartaValida(numero, palo);
		if(!valida) {
			throw new IllegalArgumentException("La carta no es valida");
		}
		
		this.palo = palo;
		this.numero = numero;
		this.puntaje = puntaje(numero, palo);
	}
	
	private boolean cartaValida(int numero, char palo) {
		boolean numeroValido = false;
		boolean paloValido = false;
		int minNumero = 2;
		int maxNumero = 14;
		
		if(numero >= minNumero && numero <= maxNumero) {
			numeroValido = true;
		}
		
		if(palo == CORAZON || palo == DIAMANTE || palo == TREBOL || palo == PICA) {
			paloValido = true;
		}
		boolean valida = (numeroValido == true && paloValido == true) ? true : false;
		return valida;
	}

	public boolean mismaCarta(Carta carta){
		boolean iguales = false;
		if(palo == carta.palo() && numero == carta.numero())
			iguales = true;
		return iguales;
	}
	
	private int puntaje(int numero, char palo) {
		int puntaje = 0;
		if(numero <= 14 && numero > 10) {
			puntaje = 10;
		}
		else{
			puntaje = numero;
		}
		return puntaje;
	}
	
	public int puntaje() {
		return puntaje;
	}
	public char palo() {
		return palo;
	}
	
	public int numero() {
		return numero;
	}
	

    /**
     * @param Carta con la que calcular la sinergia.
     * 
     * @return la sinergia entre la carta desde la que se llama el metodo y la carta pasada por parametro.
     */
    public int sinergia(Carta cartaB, int numeroAleatorio){
        	int sinergia = 0;

        if(palo() == cartaB.palo())
            sinergia += 5;

        if(numero() == cartaB.numero()) 
            sinergia += 15;

        int distancia = 12 - Math.abs(puntaje() - cartaB.puntaje());
        sinergia += distancia;

        sinergia += numeroAleatorio;

		return sinergia;
	}	
}
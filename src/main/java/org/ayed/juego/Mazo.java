package org.ayed.juego;

public class Mazo {
	private static final int CARTAS_MAZO = 52;
	public static final int CARTAS_MANO = 9;
	
	private Carta[] mazo;
	private int cantidadCartas;
	
	// constructor de mazo de 52 cartas
	public Mazo() {
		this.mazo = new Carta[52];
		this.cantidadCartas = 0;
		this.formarMazo();
	}
	
	// incicializa un mazo con 52 mazo de los diferentes palos, mezcladas.
	public void formarMazo() {
		char[] palos = {'♥', '♦', '♣', '♠'};
		int[] numeros = {2,3,4,5,6,7,8,9,10,11,12,13,14};
		
		for(int i = 0; i < 4; i++) {
            for (int j = 0; j < 13; j++) {
                mazo[cantidadCartas] = new Carta(numeros[j], palos[i]);
                cantidadCartas++;
                
            } 
        }
		mezclarMazo();
	}

//BIBLIOGRAFIA estas funciones fueron sacadas de Internet
	
	public void mezclarMazo() {
		for (int i = cantidadCartas- 1; i > 0; i--) {
			int j = numeroAleatorio(0, i);

	        Carta temp = mazo[i];
	        mazo[i] = mazo[j];
	        mazo[j] = temp;
	    }
	}
	
	private int seed = 12345; // Semilla inicial

    private int siguienteRandom() {
        seed = (seed * 1103515245 + 12345) & 0x7fffffff; // Generador pseudoaleatorio
        return seed;
    }

    private int numeroAleatorio(int min, int max) {
        return min + (siguienteRandom() % (max - min + 1));
    }
// FIN BIBLIOGRAFIA
    
    
   // imprime las cartas del mazo
   public void imprimir() {
       for (int i = 0; i < cantidadCartas; i++) {
    	   System.out.println(mazo[i].numero() + " " + mazo[i].palo());
        }
    }
   
   //reparte 9 cartas del mazo
   public Carta[] repartirMano() {
	   Carta[] mano = new Carta[CARTAS_MANO];
	   
	   for(int i = 0; i < CARTAS_MANO; i++) {
		   mano[i] = mazo[cantidadCartas - 1];
		   cantidadCartas --;
	   }
	   return mano;	   
   }
   
   /*
    * preCondicion: ingresar no mas de 52 mazo 
    * postCondicion: devuelve una vector con la cantidad de mazo pedidaa
    */
   public Carta[] repartir(int cantmazo) {
	   Carta[] mano = new Carta[cantmazo];
	   for(int i = 0 ; i < cantmazo; i++) {
		   mano[i] = mazo[cantidadCartas - 1];
		   cantidadCartas --;
	   }
	   return mano;
   }
   
	public int[][] sinergiaEntreCartas(int numeroAleatorio){
		int [][] sinergias = new int [52][52];
		 for (int i = 0; i < 52; i++) {
            for (int j = i + 1; j < 52; j++) {
                int valor = mazo[i].sinergia(mazo[j], numeroAleatorio(0, 3));
                sinergias[i][j] = valor;
                sinergias[j][i] = valor; // simétrico
            }
        }
		return sinergias;
	}
	
}



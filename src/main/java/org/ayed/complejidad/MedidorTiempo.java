package org.ayed.complejidad;

public class MedidorTiempo {

    private long inicio;
    private long fin;

    /**
     * Marca el tiempo de inicio de la ejecución.
     */
    public void iniciar() {
        inicio = System.nanoTime();
    }

    /**
     * Marca el tiempo de fin de la ejecución.
     */
    public void finalizar() {
        fin = System.nanoTime();
    }

    /**
     * Devuelve el tiempo transcurrido en nanosegundos.
     *
     * @return Tiempo en nanosegundos.
     */
    public long tiempoEnNanosegundos() {
        return fin - inicio;
    }

    /**
     * Devuelve el tiempo transcurrido en milisegundos.
     *
     * @return Tiempo en milisegundos.
     */
    public double tiempoEnMilisegundos() {
        return (fin - inicio) / 1_000_000.0;
    }

    /**
     * Registra el tiempo de ejecución de una trampa en el archivo de complejidad.
     *
     * @param nombreAlgoritmo Nombre de la trampa ejecutada.
     * @param tiempoMs        Tiempo de ejecución en milisegundos.
     */
    public static void registrar(String nombreAlgoritmo, double tiempoMs) {
        ArchivoComplejidad.registrarResultado(nombreAlgoritmo, tiempoMs, -1, -1);
    }
}
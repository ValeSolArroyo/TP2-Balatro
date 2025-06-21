package org.ayed.complejidad;

public class MedidorEspacial {

    private static long memoriaAntes;
    private static long memoriaDespues;

    /**
     * Marca el inicio de la medición de memoria.
     * Se recomienda llamar justo antes de ejecutar la trampa.
     */
    public static void iniciarMedicion() {
        System.gc(); // Forzar recolección de basura para mayor precisión
        memoriaAntes = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }

    /**
     * Marca el final de la medición de memoria y registra el resultado
     * en el archivo de complejidad.
     *
     * @param nombreAlgoritmo Nombre del algoritmo/trampa que se midió.
     */
    public static void finalizarMedicion(String nombreAlgoritmo) {
        System.gc();
        memoriaDespues = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long memoriaUsada = memoriaDespues - memoriaAntes;

        // Pasamos -1 en tiempo porque esta clase solo mide memoria
        // Pasamos -1 en memoriaTotal porque no medimos ese dato aquí
        ArchivoComplejidad.registrarResultado(nombreAlgoritmo, -1, memoriaUsada, -1);
    }
}
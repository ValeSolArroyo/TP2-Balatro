package org.ayed.tda.vector;

public class VectorEstatico<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector Estático.
     *
     * @param tamanio Tamaño físico del vector.
     *                No puede ser negativo.
     * @throws ExcepcionVector si el tamaño físico es negativo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(int tamanio) {
        if (tamanio < 0){
            throw new ExcepcionVector("El tamanio fisico no puede ser negativo");
        }

        tamanioLogico = 0;
        tamanioFisico = tamanio;
        datos = (T[]) new Object[tamanio];
    }

    /**
     * Constructor de copia de Vector Estático.
     *
     * @param vectorEstatico Vector a copiar.
     *                       No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(VectorEstatico<T> vectorEstatico) {
        if (vectorEstatico == null){
            throw new ExcepcionVector("El vector no puede ser nulo");
        }
        this.tamanioFisico = vectorEstatico.tamanioMaximo();
        this.tamanioLogico = vectorEstatico.tamanio();
        this.datos = (T[]) new Object[tamanioFisico];
        System.arraycopy(vectorEstatico.datos, 0, datos, 0, tamanioFisico);
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     * @throws ExcepcionVector si el vector está lleno.
     */
    public void agregar(T dato) {
        if (tamanioLogico >= tamanioFisico){
            throw new ExcepcionVector("El vector esta lleno, no se pueden agregar mas elementos");
        }
        datos[tamanioLogico] = dato;
        tamanioLogico = tamanioLogico + 1;
    }

    /**
     * Agrega un dato al vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * agregar(9, 2);
     * >> [1, 3, 9, 2, 7, 0]
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño del vector.
     * @throws ExcepcionVector si el vector está lleno,
     *                         o si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if(tamanioLogico >= tamanioFisico){
            throw new ExcepcionVector("El vector esta lleno, no se pueden agregar mas elementos");
        }

        if(indice < 0 || indice > tamanioLogico){
            throw new ExcepcionVector("El indice pasado (" + indice + ") no es valido");
        }
        for (int contador = tamanioLogico; contador > indice; contador--) {
            datos[contador] = datos[contador - 1];
        }
        datos[indice] = dato;
        tamanioLogico = tamanioLogico + 1;
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (tamanioLogico == 0){
            throw new ExcepcionVector("El vector esta vacio");
        }
        T elementoBorrado = datos[tamanioLogico - 1];
        tamanioLogico = tamanioLogico - 1;

        return elementoBorrado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * eliminar(1);
     * >> [1, 2, 7, 0]
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío,
     *                         o si el índice no es válido.
     */
    public T eliminar(int indice) {
        if (tamanioLogico == 0){
            throw new ExcepcionVector("El vector esta vacio");
        }

        if (indice < 0 || indice >= tamanioLogico){
            throw new ExcepcionVector("El indice pasado (" + indice + ") no es valido");
        }

        T elementoBorrado = datos[indice];

        for (int contador = indice; contador < tamanioLogico - 1; contador++){
            datos[contador] = datos[contador + 1];
        }

        tamanioLogico = tamanioLogico - 1;

        return elementoBorrado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato en el índice indicado.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
        if (indice < 0 || indice >= tamanioLogico){
            throw new ExcepcionVector("El indice pasado (" + indice + ") no es valido");
        }
        return datos[indice];
    }

    /**
     * Modifica el dato del vector en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        if (indice < 0 || indice >= tamanioLogico){
            throw new ExcepcionVector("El indice pasado (" + indice + ") no es valido");
        }
        datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector.
     *
     * @return el tamaño del vector.
     */
    public int tamanio() {
        return tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo de datos del vector.
     *
     * @return el tamaño máximo del vector.
     */
    public int tamanioMaximo() {
        return tamanioFisico;
    }

    /**
     * Evalúa si el vector está vacío.
     *
     * @return true si el vector está vacío.
     */
    public boolean vacio() {
        boolean esVacio = false;
        if (tamanioLogico == 0){
            esVacio = true;
        }
        return esVacio;
    }

    public void mostrar() { // Permite mostrar el vector con formato vector (es algo estetico)
        int contador;

        System.out.print("[");
        for (contador = 0; contador < tamanioLogico; contador++) {
            System.out.print(datos[contador]);
            if (contador < tamanioLogico - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }
}
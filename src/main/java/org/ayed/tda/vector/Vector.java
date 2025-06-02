package org.ayed.tda.vector;

public class Vector<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector.
     */
    @SuppressWarnings("unchecked")
    public Vector() {
        tamanioFisico = 0;
        tamanioLogico = 0;
        datos = (T[]) new Object[this.tamanioFisico];
    }

    /**
     * Constructor de copia de Vector.
     *
     * @param vector Vector a copiar.
     *               No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public Vector(Vector<T> vector) {
        if (vector == null) {
            throw new ExcepcionVector("El vector a copiar esta vacio");
        }

        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[tamanioFisico];
        System.arraycopy(vector.datos, 0, this.datos, 0, tamanioFisico);
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        if (tamanioFisico != 0) {

            if (tamanioLogico < tamanioFisico) {
                datos[tamanioLogico] = dato;
                tamanioLogico = tamanioLogico + 1;
            }
            else {
                redimensionar(tamanioFisico * 2);
                agregar(dato);
            }
        }
        else {
            redimensionar(tamanioFisico + 1);
            agregar(dato);
        }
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
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > tamanioLogico) {
            throw new ExcepcionVector("El indice pasado (" + indice +") no es valido");
        }

        if (tamanioLogico == tamanioFisico) {

            if (tamanioFisico == 0) { // Si el MF es 0 entonces redimensiono con factor de 1
                redimensionar(tamanioFisico + 1);
            }
            else { // Si el MF es 0 entonces redimensiono con factor de 2
                redimensionar(tamanioFisico * 2);
            }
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

        if (tamanioLogico <= tamanioFisico / 2){
            redimensionar(tamanioFisico / 2);
        }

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

        if (tamanioLogico <= tamanioFisico / 2){
            redimensionar(tamanioFisico / 2);
        }
        return elementoBorrado;
    }

    /**
     * Redimensiona la capacidad del vector.
     *
     * @param nuevoTamanioFisico    Nuevo tamanio fisico del vector
     */
    @SuppressWarnings("unchecked")
    private void redimensionar(int nuevoTamanioFisico){

        //System.out.println("Redimensionando a " + nuevoTamanioFisico); No voy a mostrar mas el como redimensiona

        T[] nuevoVector = (T[]) new Object[nuevoTamanioFisico];
        System.arraycopy(datos, 0, nuevoVector, 0, Math.min(tamanioFisico, nuevoTamanioFisico));

        datos = nuevoVector;
        tamanioFisico = nuevoTamanioFisico;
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
            throw new ExcepcionVector("El indice pasado no es valido");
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
        if (indice < 0 || indice >= tamanioLogico) {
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
     * Obtiene el tamaño máximo del vector.
     * <p>
     * NOTA: Este método es únicamente para probar
     * el TDA.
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
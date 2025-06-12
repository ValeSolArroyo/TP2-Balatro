package org.ayed.tda.numeroGrande;

import org.ayed.tda.vector.VectorEstatico;

public class NumeroGrande {
    private VectorEstatico<Integer> digitos;
    private static final int MAX_DIGITOS = 50;
    private boolean esNegativo;

    public NumeroGrande() {
        this.digitos = new VectorEstatico<>(MAX_DIGITOS);
        this.digitos.agregar(0);
        this.esNegativo = false;
    }

    /**
     * Constructor.
     *
     * @param numero Representación del número como string.
     */
    public NumeroGrande(String numero) {
        if (numero.length() > MAX_DIGITOS) {
            throw new ExcepcionNumeroGrande("El número tiene más de 50 dígitos");
        }

        this.digitos = new VectorEstatico<>(MAX_DIGITOS);

        int inicio = 0;
        if (numero.charAt(0) == '-') {
            this.esNegativo = true;
            inicio = 1;
        } else {
            this.esNegativo = false;
        }
        for (int i = inicio; i < numero.length(); i++) {
            char c = numero.charAt(i); // Agarra los caracteres uno por uno
            if (!Character.isDigit(c)) {
                throw new ExcepcionNumeroGrande("El número contiene caracteres inválidos");
            }
            this.digitos.agregar(Character.getNumericValue(c)); // Convierte el caracter a número entero y lo guarda en
                                                                // el vector
        }

        if (this.digitos.tamanio() == 0) {
            this.digitos.agregar(0);
        }
    }

    /**
     * Agrega el dígito en el índice indicado.
     *
     * @param digito Dígito a agregar.
     * @param indice Índice a agregar.
     */
    public void agregarDigito(char digito, int indice) {
        if (!Character.isDigit(digito)) {
            throw new ExcepcionNumeroGrande("Debe ser un dígito entre '0' y '9'");
        }

        if (digitos.tamanio() >= MAX_DIGITOS) {
            throw new ExcepcionNumeroGrande("Ya hay 50 dígitos");
        }

        if (indice < 0 || indice > digitos.tamanio()) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }

        digitos.agregar(digitos.dato(digitos.tamanio() - 1));

        for (int i = digitos.tamanio() - 2; i > indice - 1; i--) {
            digitos.modificarDato(digitos.dato(i), i + 1);
        }
        digitos.modificarDato(digito - '0', indice);
    }

    /**
     * Modifica el dígito en el índice indicado.
     *
     * @param digito Dígito a modificar.
     * @param indice Índice a modificar.
     */
    public void modificarDigito(char digito, int indice) {
        digitos.modificarDato(digito - '0', indice);
    }

    /**
     * Elimina el dígito en el índice indicado.
     *
     * @param indice Índice a eliminar.
     */
    public void eliminarDigito(int indice) {
        digitos.eliminar(indice);
    }

    /**
     * Suma este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la suma.
     */
    public NumeroGrande sumar(NumeroGrande n2) {
        // Caso 1: Igual signo, se suma normal
        if (this.esNegativo == n2.esNegativo) {
            NumeroGrande resultado = sumarAbsolutos(this, n2);
            resultado.esNegativo = this.esNegativo;
            return resultado;
        } else {
            // Caso 2: Diferente signo, resta el mayor absoluto menos el menor
            if (compararAbsoluto(this, n2) >= 0) {
                NumeroGrande resultado = restarAbsolutos(this, n2);
                resultado.esNegativo = this.esNegativo;
                return resultado;
            } else {
                NumeroGrande resultado = restarAbsolutos(n2, this);
                resultado.esNegativo = n2.esNegativo;
                return resultado;
            }
        }
    }

    /**
     * Resta este número con otro.
     *
     * @param n2 Otro número (sustraendo).
     * @return el resultado de la resta.
     */
    public NumeroGrande restar(NumeroGrande n2) {
        NumeroGrande opuesto = new NumeroGrande();
        opuesto.digitos = n2.digitos;
        opuesto.esNegativo = !n2.esNegativo;
        return this.sumar(opuesto);
    }

    /**
     * Suma los valores absolutos (ignora signos) de dos números.
     * 
     * @param a Primer número.
     * @param b Segundo número.
     * @return Un nuevo NumeroGrande con la suma de los valores absolutos.
     */
    private NumeroGrande sumarAbsolutos(NumeroGrande a, NumeroGrande b) {
        VectorEstatico<Integer> resultadoInvertido = new VectorEstatico<>(MAX_DIGITOS);

        int i = a.digitos.tamanio() - 1;
        int j = b.digitos.tamanio() - 1;
        int acarreo = 0;

        while (i >= 0 || j >= 0 || acarreo > 0) {
            int digito1 = (i >= 0) ? a.digitos.dato(i) : 0;
            int digito2 = (j >= 0) ? b.digitos.dato(j) : 0;

            int suma = digito1 + digito2 + acarreo;
            resultadoInvertido.agregar(suma % 10); // Agrega el digito
            acarreo = suma / 10; // Guarda el acarreo

            i--;
            j--;
        }

        NumeroGrande resultado = new NumeroGrande();
        resultado.digitos = new VectorEstatico<>(MAX_DIGITOS);

        // Invierte el resulatdo para que quede bien
        for (int k = resultadoInvertido.tamanio() - 1; k >= 0; k--) {
            resultado.digitos.agregar(resultadoInvertido.dato(k));
        }

        return resultado;
    }

    /**
     * Resta los valores absolutos de dos números.
     * 
     * @param a Primer número.
     * @param b Segundi número.
     * @return Un nuevo NumeroGrande con la resta de los valores absolutos.
     */
    private NumeroGrande restarAbsolutos(NumeroGrande a, NumeroGrande b) {
        VectorEstatico<Integer> resultadoInvertido = new VectorEstatico<>(MAX_DIGITOS);

        int i = a.digitos.tamanio() - 1;
        int j = b.digitos.tamanio() - 1;
        int prestado = 0;

        while (i >= 0 || j >= 0) {
            int digito1 = (i >= 0) ? a.digitos.dato(i) : 0;
            int digito2 = (j >= 0) ? b.digitos.dato(j) : 0;

            int resta = digito1 - digito2 - prestado;

            // Si no alcanza para restar, pide prestado
            if (resta < 0) {
                resta += 10;
                prestado = 1;
            } else {
                prestado = 0;
            }

            resultadoInvertido.agregar(resta);
            i--;
            j--;
        }

        // Eliminar ceros a la izquierda
        while (resultadoInvertido.tamanio() > 1 && resultadoInvertido.dato(resultadoInvertido.tamanio() - 1) == 0) {
            resultadoInvertido.eliminar(resultadoInvertido.tamanio() - 1);
        }

        NumeroGrande resultado = new NumeroGrande();
        resultado.digitos = new VectorEstatico<>(MAX_DIGITOS);
        for (int k = resultadoInvertido.tamanio() - 1; k >= 0; k--) {
            resultado.digitos.agregar(resultadoInvertido.dato(k));
        }

        return resultado;
    }

    /**
     * Compara los valores absolutos de dos NumeroGrande.
     * 
     * @param a Primer número.
     * @param b Segundo número.
     * @return -1 si a < b, 1 si a > b, 0 si a = b.
     */
    private int compararAbsoluto(NumeroGrande a, NumeroGrande b) {
        int tamanio1 = a.digitos.tamanio();
        int tamanio2 = b.digitos.tamanio();

        if (tamanio1 < tamanio2)
            return -1;
        if (tamanio1 > tamanio2)
            return 1;

        for (int i = 0; i < tamanio1; i++) {
            int digito1 = a.digitos.dato(i);
            int digito2 = b.digitos.dato(i);
            if (digito1 < digito2)
                return -1;
            if (digito1 > digito2)
                return 1;
        }

        return 0;
    }

    /**
     * Compara dos NumeroGrande 
     * 
     * @param a Primer número.
     * @param b Segundo número.
     * @return -1 si a < b, 1 si a > b, 0 si a = b.
     */
    public int comparar(NumeroGrande otro) {
        // Comparar signos
        if (this.esNegativo && !otro.esNegativo)
            return -1;
        if (!this.esNegativo && otro.esNegativo)
            return 1;
        // Comparar valores absolutos
        int comparacion = compararAbsoluto(this, otro);
        return this.esNegativo ? -comparacion : comparacion;
    }

    /**
     * Multiplica este número con otro.
     *
     * @param n2 Otro número.
     * @return el resultado de la multiplicación.
     */
    public NumeroGrande multiplicar(NumeroGrande n2) {
        NumeroGrande resultado = new NumeroGrande("0");

        int tamanio1 = this.digitos.tamanio();
        int tamanio2 = n2.digitos.tamanio();

        for (int i = tamanio2 - 1; i >= 0; i--) {
            int digitoB = n2.digitos.dato(i);
            VectorEstatico<Integer> parcialInvertido = new VectorEstatico<>(MAX_DIGITOS);

            int acarreo = 0;

            for (int j = tamanio1 - 1; j >= 0; j--) {
                int digitoA = this.digitos.dato(j);
                int prod = digitoA * digitoB + acarreo;
                parcialInvertido.agregar(prod % 10);
                acarreo = prod / 10;
            }

            if (acarreo > 0) {
                parcialInvertido.agregar(acarreo);
            }

            NumeroGrande parcial = new NumeroGrande();
            parcial.digitos = new VectorEstatico<>(MAX_DIGITOS);
            for (int k = parcialInvertido.tamanio() - 1; k >= 0; k--) {
                parcial.digitos.agregar(parcialInvertido.dato(k));
            }

            for (int z = 0; z < tamanio2 - 1 - i; z++) {
                parcial.digitos.agregar(0); // Desplazar con ceros a la derecha
            }

            resultado = resultado.sumar(parcial);
        }

        resultado.esNegativo = (this.esNegativo != n2.esNegativo) && !resultado.toString().equals("0");

        // Elimina ceros a la izquierda
        while (resultado.digitos.tamanio() > 1 && resultado.digitos.dato(0) == 0) {
            resultado.digitos.eliminar(0);
        }

        return resultado;
    }

    /**
     * Divide este número (dividendo) con otro.
     *
     * @param n2 Otro número (divisor).
     * @return el resultado de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande dividir(NumeroGrande n2) {
        if (n2.toString().equals("0")) {
            throw new ExcepcionNumeroGrande("No se puede dividir por cero.");
        }

        NumeroGrande divisorAbs = n2.absoluto();
        NumeroGrande cociente = new NumeroGrande("0");
        NumeroGrande resto = new NumeroGrande("0");

        for (int i = 0; i < this.digitos.tamanio(); i++) {
            resto.digitos.agregar(this.digitos.dato(i));

            while (resto.digitos.tamanio() > 1 && resto.digitos.dato(0) == 0) {
                resto.eliminarDigito(0);
            }

            int cuenta = 0;
            while (compararAbsoluto(resto, divisorAbs) >= 0) {
                resto = restarAbsolutos(resto, divisorAbs);
                cuenta++;
            }
            cociente.digitos.agregar(cuenta);
        }

        while (cociente.digitos.tamanio() > 1 && cociente.digitos.dato(0) == 0) {
            cociente.eliminarDigito(0);
        }

        cociente.esNegativo = (this.esNegativo != n2.esNegativo) && !cociente.toString().equals("0");
        return cociente;
    }

    /**
     * Obtiene el resto de dividir este
     * número (dividendo) con otro.
     *
     * @param n2 Otro número (divisor).
     * @return el resto de la división.
     * @throws ExcepcionNumeroGrande si el divisor es 0.
     */
    public NumeroGrande resto(NumeroGrande n2) {
        if (n2.toString().equals("0")) {
            throw new ExcepcionNumeroGrande("No se puede dividir por cero.");
        }

        NumeroGrande cociente = this.dividir(n2);
        NumeroGrande producto = cociente.multiplicar(n2);
        NumeroGrande resto = this.restar(producto);

        if (!resto.toString().equals("0")) {
            resto.esNegativo = this.esNegativo;
        }

        return resto;
    }

    /**
     * Devuelve una copia del número actual en valor absoluto.
     *
     * @return Una nueva instancia de NumeroGrande sin signo negativo.
     */
    private NumeroGrande absoluto() {
        NumeroGrande copia = new NumeroGrande();
        copia.digitos = new VectorEstatico<>(MAX_DIGITOS);
        for (int i = 0; i < this.digitos.tamanio(); i++) {
            copia.digitos.agregar(this.digitos.dato(i));
        }
        copia.esNegativo = false;
        return copia;
    }

    /**
     * Convierte el número a su representación en string.
     * 
     * @return El número como string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (esNegativo) {
            sb.append("-");
        }
        for (int i = 0; i < digitos.tamanio(); i++) {
            sb.append(digitos.dato(i));
        }
        return sb.toString();
    }
}

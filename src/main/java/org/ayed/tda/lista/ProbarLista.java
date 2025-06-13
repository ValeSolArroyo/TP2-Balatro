package org.ayed.tda.lista;
public class ProbarLista {

    public static void main(String[] args) {
        Lista<Integer> listaA = new Lista<>();
        listaA.agregar(9);
        listaA.agregar(5);
        listaA.agregar(7);
        listaA.modificarDato(3, 1);
        System.out.println("Lista A:");
        listaA.mostrar();
       // Integer eliminado = listaA.eliminar();
        //System.out.println(eliminado);
        Lista<Integer> listaB = new Lista<Integer>(listaA);
        System.out.println("Lista B:");
        listaB.mostrar();

    }
}
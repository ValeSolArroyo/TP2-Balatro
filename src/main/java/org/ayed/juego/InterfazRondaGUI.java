package org.ayed.juego;

import javax.swing.*;
import java.awt.*;

public class InterfazRondaGUI {
    private JFrame ventana;
    private JTextArea areaCartas;
    private JTextArea areaJugando;
    private JTextArea areaJokers;
    private JLabel labelPuntaje;

    private Mano mano;
    private int[][] grafoSinergia;
    private Mazo mazo;
    private Runnable onFinishCallback;

    public InterfazRondaGUI(Mano mano, int[][] grafoSinergia, Mazo mazo, Runnable onFinishCallback) {
        this.mano = mano;
        this.grafoSinergia = grafoSinergia;
        this.mazo = mazo;
        this.onFinishCallback = onFinishCallback;

        ventana = new JFrame("Ronda de Juego");
        ventana.setSize(600, 600);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        JPanel centro = new JPanel(new GridLayout(3, 1));
        areaCartas = new JTextArea();
        areaJugando = new JTextArea();
        areaJokers = new JTextArea();
        areaCartas.setEditable(false);
        areaJugando.setEditable(false);
        areaJokers.setEditable(false);
        centro.add(new JScrollPane(areaCartas));
        centro.add(new JScrollPane(areaJugando));
        centro.add(new JScrollPane(areaJokers));

        JPanel botones = new JPanel(new FlowLayout());
        JButton botonFuerzaBruta = new JButton("Trampa Fuerza Bruta");
        JButton botonGreedy = new JButton("Trampa Greedy");
        JButton botonAgregarCarta = new JButton("Agregar carta manual");
        JButton botonJugar = new JButton("Jugar Mano");

        botonFuerzaBruta.addActionListener(e -> aplicarTrampaFuerzaBruta());
        botonGreedy.addActionListener(e -> aplicarTrampaGreedy());
        botonAgregarCarta.addActionListener(e -> agregarCartaManual());
        botonJugar.addActionListener(e -> jugarMano());

        botones.add(botonFuerzaBruta);
        botones.add(botonGreedy);
        botones.add(botonAgregarCarta);
        botones.add(botonJugar);

        labelPuntaje = new JLabel("Puntaje: -");

        ventana.add(centro, BorderLayout.CENTER);
        ventana.add(botones, BorderLayout.SOUTH);
        ventana.add(labelPuntaje, BorderLayout.NORTH);
    }

    public void mostrar() {
        actualizarVista();
        ventana.setVisible(true);
    }

    private void actualizarVista() {
        StringBuilder sbMano = new StringBuilder("Cartas en mano:\n");
        for (int i = 0; i < 10; i++) {
            Carta c = mano.obtenerCarta(i);
            sbMano.append("[" + i + "] ").append(c.numero()).append(c.palo()).append(" (" + c.puntaje() + ")\n");
        }
        areaCartas.setText(sbMano.toString());

        StringBuilder sbJugando = new StringBuilder("Cartas seleccionadas:\n");
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            Carta c = mano.obtenerCartaJugando(i);
            sbJugando.append("- ").append(c.numero()).append(c.palo()).append(" (" + c.puntaje() + ")\n");
        }
        areaJugando.setText(sbJugando.toString());

        labelPuntaje.setText("Puntaje: " + mano.calcularPuntajeTotal());
    }

    private void aplicarTrampaFuerzaBruta() {
        Carta[] resultado = Trampa.mejorManoFuerzaBruta(mano.cartasEnMano(), grafoSinergia, mazo);
        mano.setterCartasTrampa(resultado);
        actualizarVista();
    }

    private void aplicarTrampaGreedy() {
        Carta[] resultado = Trampa.mejorManoGreedy(mano.cartasEnMano(), grafoSinergia, mazo);
        mano.setterCartasTrampa(resultado);
        actualizarVista();
    }

    private void agregarCartaManual() {
        String input = JOptionPane.showInputDialog("Índices de cartas a agregar (0-9), separados por coma:");
        if (input == null) return;
        String[] partes = input.split(",");
        for (String parte : partes) {
            try {
                int i = Integer.parseInt(parte.trim());
                mano.agregarCarta(mano.obtenerCarta(i));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ventana, "Índice inválido: " + parte);
            }
        }
        actualizarVista();
    }

    private void jugarMano() {
    JOptionPane.showMessageDialog(ventana, "Puntaje final: " + mano.calcularPuntajeTotal());
    ventana.dispose();
    if (onFinishCallback != null) {
        onFinishCallback.run(); // avisar al Menu
    }
}

}

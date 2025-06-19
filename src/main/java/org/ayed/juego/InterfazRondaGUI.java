package org.ayed.juego;

import javax.swing.*;
import java.awt.*;

public class InterfazRondaGUI {
    private JFrame ventana;
    private JPanel panelCartas;
    private JPanel panelJugando;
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
        ventana.setSize(1000, 800);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        // Panel central con cartas
        JPanel centro = new JPanel(new GridLayout(2, 1));

        panelCartas = new JPanel(new FlowLayout());
        panelJugando = new JPanel(new FlowLayout());

        centro.add(panelCartas);
        centro.add(panelJugando);

        // Botones abajo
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
        labelPuntaje.setFont(new Font("SansSerif", Font.BOLD, 18));
        labelPuntaje.setHorizontalAlignment(SwingConstants.CENTER);

        ventana.add(centro, BorderLayout.CENTER);
        ventana.add(botones, BorderLayout.SOUTH);
        ventana.add(labelPuntaje, BorderLayout.NORTH);
    }

    public void mostrar() {
        actualizarVista();
        ventana.setVisible(true);
    }

    private void actualizarVista() {
        panelCartas.removeAll();
        panelJugando.removeAll();
    
        for (int i = 0; i < 10; i++) {
            Carta carta = mano.obtenerCarta(i);
    
            CartaVisual visual = new CartaVisual(carta, () -> {
                if (cartaSeleccionada(carta)) {
                    mano.removerCarta(carta);
                } else {
                    if (mano.cantCartasJugando() >= 5) {
                        JOptionPane.showMessageDialog(ventana, "No podés seleccionar más de 5 cartas.");
                        return;
                    }
                    mano.agregarCarta(carta);
                }
                actualizarVista(); // refrescar visualización
            });
    
            panelCartas.add(visual);
        }
    
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            Carta jugada = mano.obtenerCartaJugando(i);
            panelJugando.add(new CartaVisual(jugada, null)); // sin interacción
        }
    
        labelPuntaje.setText("Puntaje: " + mano.calcularPuntajeTotal());
    
        panelCartas.revalidate();
        panelCartas.repaint();
        panelJugando.revalidate();
        panelJugando.repaint();
    }
    

    private boolean cartaSeleccionada(Carta carta) {
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            if (mano.obtenerCartaJugando(i).mismaCarta(carta)) {
                return true;
            }
        }
        return false;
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



package org.ayed.juego;

import javax.swing.*;
import java.awt.*;

public class InterfazRondaGUI {
    private JFrame ventana;
    private JPanel panelCartas;
    private JPanel panelJugando;
    private JPanel panelJokers;
    private JLabel labelPuntaje;

    private Mano mano;
    private int[][] grafoSinergia;
    private Mazo mazo;
    private Runnable onFinishCallback;

    public InterfazRondaGUI(Mano mano, int[][] grafoSinergia, Mazo mazo, Runnable onFinishCallback) {
        this.mano = mano;
        this.grafoSinergia = grafoSinergia;
        this.mazo = mazo;
        this.onFinishCallback = onFinishCallback; // Callback para avisar al menú cuando se termine la ronda

        ventana = new JFrame("Ronda de Juego");
        ventana.setSize(1000, 800);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        //Icono
        ImageIcon iconoVentana = new ImageIcon(getClass().getResource("/org/ayed/juego/balatro.png"));
        ventana.setIconImage(iconoVentana.getImage());

        // Panel central
        JPanel centro = new JPanel(new GridLayout(3, 1));
        panelCartas = new JPanel(new FlowLayout());
        panelJugando = new JPanel(new FlowLayout());
        panelJokers = new JPanel(new FlowLayout());

        centro.add(panelCartas);
        centro.add(panelJugando);
        centro.add(panelJokers);
        
        // Botones abajo
        JPanel botones = new JPanel(new FlowLayout());
        JButton botonFuerzaBruta = new JButton("Trampa Fuerza Bruta");
        JButton botonGreedy = new JButton("Trampa Greedy");
        JButton botonGenerativo = new JButton("Trampa Generativo");
        JButton botonJugar = new JButton("Jugar Mano");

        botonFuerzaBruta.addActionListener(e -> aplicarTrampaFuerzaBruta());
        botonGreedy.addActionListener(e -> aplicarTrampaGreedy());
        botonGenerativo.addActionListener(e -> aplicarTrampaGenerativa());
        botonJugar.addActionListener(e -> jugarMano());

        botones.add(botonFuerzaBruta);
        botones.add(botonGreedy);
        botones.add(botonGenerativo);
        botones.add(botonJugar);

        // Puntaje
        labelPuntaje = new JLabel("Puntaje: -");
        labelPuntaje.setFont(new Font("Consolas", Font.BOLD, 24));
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
        panelJokers.removeAll();

        // Cartas disponibles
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
    
        // Cartas seleccionadas
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            Carta jugada = mano.obtenerCartaJugando(i);
            panelJugando.add(new CartaVisual(jugada, null)); // sin interacción
        }

        // Mostrar jokers con estilo y clickeables
        for (int i = 0; i < 10; i++) {
            Joker j = mano.obtenerJokerDisponible(i);
            boolean activo = mano.jokerEnUso(j.nombre());
            JokerVisual visual = new JokerVisual(j, activo, () -> {
                try {
                    if (mano.jokerEnUso(j.nombre())) {
                        mano.noUsarJoker(new String[] { j.nombre() }, 1);
                    } else {
                        mano.usarJoker(new String[] { j.nombre() }, 1);
                    }
                    actualizarVista();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ventana, "Error: " + ex.getMessage());
                }
            });
            panelJokers.add(visual);
        }
        
        labelPuntaje.setText("Puntaje: " + mano.calcularPuntajeTotal());
    
        // Actualizar paneles
        panelCartas.revalidate();
        panelCartas.repaint();
        panelJugando.revalidate();
        panelJugando.repaint();
        panelJokers.revalidate();
        panelJokers.repaint();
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

    private void aplicarTrampaGenerativa() {
        Carta[] resultado = Trampa.algoritmoGenerativo(3).cartasEnMano();
        mano.setterCartasTrampa(resultado);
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
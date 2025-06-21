package org.ayed.interfaz;

import javax.swing.*;
import java.awt.*;

import org.ayed.juego.Carta;
import org.ayed.juego.Joker;
import org.ayed.juego.Mano;
import org.ayed.juego.Mazo;
import org.ayed.juego.Trampa;
import org.ayed.tda.numeroGrande.NumeroGrande;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class InterfazRondaGUI {
    private JFrame ventana;
    private JPanel panelCartas, panelJugando, panelJokers;
    private JLabel labelPuntaje,labelObjetivo;

    private Mano mano;
    private int[][] grafoSinergia;
    private Mazo mazo;
    private Runnable onFinishCallback;
    private int rondaActual;   

    public InterfazRondaGUI(Mano mano, int[][] grafoSinergia, Mazo mazo, int rondaActual, Runnable onFinishCallback) {
        this.mano = mano;
        this.grafoSinergia = grafoSinergia;
        this.mazo = mazo;
        this.rondaActual = rondaActual;
        this.onFinishCallback = onFinishCallback; // Callback para avisar al menú cuando se termine la ronda

        ventana = new JFrame("Ronda de Juego");
        ventana.setSize(1150, 750);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Fondo personalizado
        ImageIcon fondoIcon = new ImageIcon(getClass().getResource("/org/ayed/interfaz/fondo.png"));
        FondoPanel fondo = new FondoPanel(fondoIcon.getImage(), 0.8f);
        fondo.setLayout(new BorderLayout());
        ventana.setContentPane(fondo);

        //Icono
        ImageIcon iconoVentana = new ImageIcon(getClass().getResource("/org/ayed/interfaz/balatro.png"));
        ventana.setIconImage(iconoVentana.getImage());

        // Panel central
        JPanel centro = new JPanel(new GridLayout(3, 1));
        centro.setOpaque(false); // Hacer transparente el panel central
        panelCartas = new JPanel(new FlowLayout());
        panelCartas.setOpaque(false);
        panelJugando = new JPanel(new FlowLayout());
        panelJugando.setOpaque(false);
        panelJokers = new JPanel(new FlowLayout());
        panelJokers.setOpaque(false);

        centro.add(panelCartas);
        centro.add(panelJugando);
        centro.add(panelJokers);
        
        // Botones abajo
        JPanel botones = new JPanel(new FlowLayout());
        botones.setOpaque(false); // Hacer transparente el panel de botones
        JButton botonFuerzaBruta = new JButton("Trampa Fuerza Bruta");
        JButton botonGreedy = new JButton("Trampa Greedy");
        JButton botonGenerativo = new JButton("Trampa Generativo");
        JButton botonJugar = new JButton("Jugar Mano");

        botonFuerzaBruta.addActionListener(e -> aplicarTrampaFuerzaBruta());
        botonGreedy.addActionListener(e -> aplicarTrampaGreedy());
        botonGenerativo.addActionListener(e -> aplicarTrampaGenerativa());
        botonJugar.addActionListener(e -> jugarMano());

        // Estilizar botones
        Color colorBotones = new Color(20, 89, 156);
        estilizarBoton(botonFuerzaBruta, colorBotones, Color.WHITE);
        estilizarBoton(botonGreedy, colorBotones, Color.WHITE);
        estilizarBoton(botonGenerativo, colorBotones, Color.WHITE);
        estilizarBoton(botonJugar, new Color(173, 28, 26), Color.WHITE);
        botonFuerzaBruta.setPreferredSize(new Dimension(230, 50));
        botonGreedy.setPreferredSize(new Dimension(230, 50));
        botonGenerativo.setPreferredSize(new Dimension(230, 50));
        botonJugar.setPreferredSize(new Dimension(230, 50));
        UIManager.put("Button.focus", new Color(0, 0, 0, 0));

        // Agregar botones al panel
        botones.add(botonFuerzaBruta);
        botones.add(botonGreedy);
        botones.add(botonGenerativo);
        botones.add(botonJugar);

        // Puntaje
        labelPuntaje = new JLabel("Puntaje: -");
        labelPuntaje.setFont(new Font("Consolas", Font.BOLD, 30));
        labelPuntaje.setHorizontalAlignment(SwingConstants.CENTER);
        labelPuntaje.setForeground(Color.WHITE);

        labelObjetivo = new JLabel("Objetivo: " + calcularObjetivo().toString());
        labelObjetivo.setFont(new Font("Consolas", Font.BOLD, 30));
        labelObjetivo.setHorizontalAlignment(SwingConstants.CENTER);
        labelObjetivo.setForeground(Color.WHITE);

        JPanel panelArriba = new JPanel(new GridLayout(1, 2));
        panelArriba.setOpaque(false); // Hacer transparente el panel de arriba
        panelArriba.add(labelPuntaje);
        panelArriba.add(labelObjetivo);

        fondo.add(panelArriba, BorderLayout.NORTH);
        fondo.add(centro, BorderLayout.CENTER);
        fondo.add(botones, BorderLayout.SOUTH);
    }
    
    private NumeroGrande calcularObjetivo() {
        NumeroGrande base = new NumeroGrande("100");
        NumeroGrande incremento = new NumeroGrande(String.valueOf(rondaActual * 50));
        return base.sumar(incremento);
    }

    public static class FondoPanel extends JPanel {
        private Image imagen;
        private float opacidad;

        public FondoPanel(Image imagen, float opacidad) {
            this.imagen = imagen;
            this.opacidad = opacidad;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (imagen != null) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacidad));
                g2.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
                g2.dispose();
            }
        }
    }

    private void estilizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setFocusPainted(false);
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setFont(new Font("Consolas", Font.BOLD, 20));
        boton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);


        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(fondo.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(fondo);
            }
        });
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
            if (j != null) {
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
        NumeroGrande puntajeFinal = mano.calcularPuntajeTotal();

        StringBuilder resumen = new StringBuilder();
        resumen.append("🃏 Cartas Jugadas:\n");
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            Carta c = mano.obtenerCartaJugando(i);
            resumen.append("• ").append(c.numero()).append(c.palo()).append(" (P: ").append(c.puntaje()).append(")\n");
        }

        resumen.append("\n↔ Sinergías:\n");
        for (int i = 0; i < mano.cantCartasJugando(); i++) {
            Carta a = mano.obtenerCartaJugando(i);
            for (int j = i + 1; j < mano.cantCartasJugando(); j++) {
                Carta b = mano.obtenerCartaJugando(j);
                int idA = mazo.buscarCarta(a);
                int idB = mazo.buscarCarta(b);
                int sinergia = grafoSinergia[idA][idB];
                resumen.append("- ")
                        .append(a.numero()).append(a.palo()).append(" ↔ ")
                        .append(b.numero()).append(b.palo())
                        .append(" = ").append(sinergia).append("\n");
            }
        }

        resumen.append("\n🏆 Puntaje Total: ").append(puntajeFinal);

        JOptionPane.showMessageDialog(ventana, resumen.toString(), "Resumen de la Ronda",
                JOptionPane.INFORMATION_MESSAGE);

        ventana.dispose();
        if (onFinishCallback != null) {
            onFinishCallback.run(); // avisar al Menu
        }
    }
}
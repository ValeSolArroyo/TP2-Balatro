package org.ayed.interfaz;

import javax.swing.*;

import org.ayed.juego.Carta;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CartaVisual extends JPanel {
    private final Carta carta;
    private boolean seleccionada = false;
    private boolean hover = false;
    private Runnable onToggleSeleccion;

    public CartaVisual(Carta carta, Runnable onToggleSeleccion) {
        this.carta = carta;
        this.onToggleSeleccion = onToggleSeleccion;

        setPreferredSize(new Dimension(100, 140));
        setOpaque(false); // Fondo transparente para permitir redibujo

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionada = !seleccionada;
                repaint();
                if (onToggleSeleccion != null) {
                    onToggleSeleccion.run();
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Sombra
        if (hover || seleccionada) {
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 15, 15);
        }

        // Fondo de la carta
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

        // Borde
        g2.setColor(seleccionada ? new Color(56, 136, 214) : Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

        // Texto: número y palo
        String palo = String.valueOf(carta.palo());
        String numero = String.valueOf(carta.numero());
        Color colorTexto = (palo.equals("♥") || palo.equals("♦")) ? Color.RED : Color.BLACK;

        g2.setColor(colorTexto);
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        g2.drawString(numero + palo, 8, 22); // Arriba izquierda
        g2.drawString(numero + palo, getWidth() - 35, getHeight() - 10); // Abajo derecha

        // Puntaje en el centro
        g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
        g2.drawString("P: " + carta.puntaje(), 10, getHeight() / 2);

        g2.dispose();
    }

    public boolean estaSeleccionada() {
        return seleccionada;
    }

    public Carta getCarta() {
        return carta;
    }
}

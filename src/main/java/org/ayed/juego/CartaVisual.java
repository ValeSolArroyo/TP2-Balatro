package org.ayed.juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CartaVisual extends JPanel {
    private final Carta carta;
    private boolean seleccionada = false;
    private Runnable onToggleSeleccion;

    public CartaVisual(Carta carta, Runnable onToggleSeleccion) {
        this.carta = carta;
        this.onToggleSeleccion = onToggleSeleccion;
        setPreferredSize(new Dimension(80, 120));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionada = !seleccionada;
                repaint();
                if (onToggleSeleccion != null) {
                    onToggleSeleccion.run();
                }
            }
        });
    }

    public Carta getCarta() {
        return carta;
    }

    public boolean estaSeleccionada() {
        return seleccionada;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (seleccionada) {
            setBackground(new Color(200, 230, 255)); // azul suave al seleccionar
        } else {
            setBackground(Color.WHITE);
        }

        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.drawString(carta.numero() + String.valueOf(carta.palo()), 10, 30);
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.drawString("P: " + carta.puntaje(), 10, 100);
    }
}


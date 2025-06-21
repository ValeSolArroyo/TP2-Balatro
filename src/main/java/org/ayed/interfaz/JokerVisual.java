package org.ayed.interfaz;

import javax.swing.*;

import org.ayed.juego.Joker;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class JokerVisual extends JPanel {
    private final Joker joker;
    private boolean activo;
    private boolean hover;
    private Runnable onClick;
    private ImageIcon icono;

    public JokerVisual(Joker joker, boolean estaActivo, Runnable onClick) {
        this.joker = joker;
        this.activo = estaActivo;
        this.hover = false;
        this.onClick = onClick;
        this.icono = new ImageIcon(getClass().getResource("/org/ayed/interfaz/balatro.png"));

        setPreferredSize(new Dimension(100, 140));
        setOpaque(false); // Para dibujar sombra y fondo

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent event) {
                activo = !activo;
                repaint();
                if (onClick != null)
                    onClick.run();
            }

            public void mouseEntered(MouseEvent event) {
                hover = true;
                repaint();
            }

            public void mouseExited(MouseEvent event) {
                hover = false;
                repaint();
            }
        });
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
        repaint();
    }

    public boolean estaActivo() {
        return activo;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Sombra
        if (hover || activo) {
            g2.setColor(new Color(0, 0, 0, 40));
            g2.fillRoundRect(5, 5, w - 10, h - 10, 15, 15);
        }

        // Fondo
        Color fondo = activo ? new Color(72, 147, 219) : Color.WHITE;
        g2.setColor(fondo);
        g2.fillRoundRect(0, 0, w - 1, h - 1, 15, 15);

        // Borde
        g2.setColor(activo ? new Color(56, 136, 214) : Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(0, 0, w - 1, h - 1, 15, 15);

        // Título centrado arriba
        g2.setColor(activo ? Color.WHITE : Color.BLACK);
        g2.setFont(new Font("Consolas", Font.BOLD, 20));
        FontMetrics fm = g2.getFontMetrics();
        String titulo = "JOKER";
        int xTitulo = (w - fm.stringWidth(titulo)) / 2;
        g2.drawString(titulo, xTitulo, 30);

        // Nombre y valor alineados a la izquierda (con margen)
        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        int margenIzquierdo = 5;
        g2.drawString(joker.nombre(), margenIzquierdo, h / 2 - 5);
        g2.drawString("x" + joker.valor(), margenIzquierdo, h / 2 + 20);

        
        // Icono del Joker
        if (icono != null) {
            int iconWidth = 40;
            int iconHeight = 40;
            int x = 60; // esquina izquierda
            int y = getHeight() - iconHeight - 5; // parte inferior con margen
            
            g2.drawImage(icono.getImage(), x, y, iconWidth, iconHeight, this);
        }
        
        g2.dispose();
    }
}
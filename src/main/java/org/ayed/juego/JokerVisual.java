package org.ayed.juego;

import javax.swing.*;
import java.awt.*;

public class JokerVisual extends JPanel {
    private Joker joker;
    private boolean activo;

    public JokerVisual(Joker joker, boolean estaActivo, Runnable onClick) {
        this.joker = joker;
        this.activo = estaActivo;

        setPreferredSize(new Dimension(80, 100));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setBackground(estaActivo ? Color.YELLOW : Color.WHITE);
        setLayout(new BorderLayout());

        JLabel nombre = new JLabel("<html><center>" + joker.nombre() + "<br>(" + joker.valor() + ")</center></html>");
        nombre.setFont(new Font("SansSerif", Font.BOLD, 12));
        nombre.setHorizontalAlignment(SwingConstants.CENTER);

        add(nombre, BorderLayout.CENTER);

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                activo = !activo;
                if (onClick != null) onClick.run();
            }
        });
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
        setBackground(activo ? Color.YELLOW : Color.WHITE);
        repaint();
    }
}

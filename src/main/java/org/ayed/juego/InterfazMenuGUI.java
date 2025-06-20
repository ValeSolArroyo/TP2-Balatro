package org.ayed.juego;

import javax.swing.*;
import java.awt.*;
import org.ayed.tda.numeroGrande.NumeroGrande;

public class InterfazMenuGUI {
    private JFrame ventana;
    private JButton botonClasificacion;
    private JButton botonJugar;
    private JButton botonSalir;

    private int ronda;
    private boolean perdio;
    private String nombre;

    private Mazo mazo;
    private Mano mano;
    private int[][] grafoSinergia;

    public InterfazMenuGUI() {
        ventana = new JFrame("Balatro - Menú Principal");
        ventana.setSize(700, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        // 1. Imagenes
        ImageIcon icono = new ImageIcon(getClass().getResource("/org/ayed/juego/balatro2.png"));
        JLabel labelImagen = new JLabel(icono);
        labelImagen.setHorizontalAlignment(JLabel.CENTER);
        ventana.add(labelImagen, BorderLayout.NORTH);

        ImageIcon iconoVentana = new ImageIcon(getClass().getResource("/org/ayed/juego/balatro.png"));
        ventana.setIconImage(iconoVentana.getImage());

        // 2. Botones en el centro
        JPanel panelBotones = new JPanel(new GridLayout(3, 1));
        botonClasificacion = new JButton("1. Ver Clasificación");
        botonJugar = new JButton("2. Jugar Partida");
        botonSalir = new JButton("0. Salir");
        botonClasificacion.setFont(new Font("Consolas", Font.BOLD, 35));
        botonJugar.setFont(new Font("Consolas", Font.BOLD, 35));
        botonSalir.setFont(new Font("Consolas", Font.BOLD, 35));

        botonClasificacion.addActionListener(e -> mostrarClasificacion());
        botonJugar.addActionListener(e -> comenzarPartida());
        botonSalir.addActionListener(e -> System.exit(0));

        panelBotones.add(botonClasificacion);
        panelBotones.add(botonJugar);
        panelBotones.add(botonSalir);

        ventana.add(panelBotones, BorderLayout.CENTER);

        ventana.setVisible(true);
    }

    private void mostrarClasificacion() {
        JOptionPane.showMessageDialog(ventana, "(WIP) Mostrar Clasificación desde CSV.");
    }

    private void comenzarPartida() {
        nombre = JOptionPane.showInputDialog("Ingrese su nombre:");
        if (nombre == null || nombre.isEmpty()) {
            return;
        }

        int numeroAleatorio = (int) (Math.random() * 5);
        mazo = new Mazo();
        grafoSinergia = mazo.sinergiaEntreCartas(numeroAleatorio);
        mano = new Mano(mazo.repartir(10));
        ronda = 0;
        perdio = false;

        jugarRondas();
    }

    private void jugarRondas() {
    if (ronda >= 3 || perdio) {
        JOptionPane.showMessageDialog(ventana, perdio ? "Perdiste la partida" : "¡Ganaste las 3 rondas!");
        return;
    }

    InterfazRondaGUI rondaGUI = new InterfazRondaGUI(mano, grafoSinergia, mazo, () -> {
        mano.calcularPuntajeTotal();
        if (mano.calcularPuntajeTotal().comparar(new NumeroGrande("150")) < 1) {
            perdio = true;
        } else {
            ronda++;
            mano = new Mano(mazo.repartir(10));
        }
        jugarRondas(); // Llamar la siguiente ronda cuando se cierra la actual
    });
    rondaGUI.mostrar();
}


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfazMenuGUI());
    }
}

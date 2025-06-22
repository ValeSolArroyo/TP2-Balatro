package org.ayed.interfaz;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.ayed.juego.ManejoArchivo;
import org.ayed.juego.Mano;
import org.ayed.juego.Mazo;
import org.ayed.tda.lista.Lista;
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
    private NumeroGrande puntajeObtenido = new NumeroGrande("0");
    private NumeroGrande puntajeFinal = new NumeroGrande("0");
    private boolean haJugado = false;

    public InterfazMenuGUI() {
        ventana = new JFrame("Balatro - Menú Principal");
        ventana.setSize(700, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());

        // 1. Imagenes
        ImageIcon icono = new ImageIcon(getClass().getResource("/org/ayed/interfaz/balatro2.png"));
        JLabel labelImagen = new JLabel(icono);
        labelImagen.setHorizontalAlignment(JLabel.CENTER);
        ventana.add(labelImagen, BorderLayout.NORTH);

        ImageIcon iconoVentana = new ImageIcon(getClass().getResource("/org/ayed/interfaz/balatro.png"));
        ventana.setIconImage(iconoVentana.getImage());

        // 2. Botones en el centro
        JPanel panelBotones = new JPanel(new GridLayout(3, 1));
        botonClasificacion = new JButton("Ver Clasificación");
        botonJugar = new JButton("Jugar Partida");
        botonSalir = new JButton("Salir");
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

        Color colorFondo = new Color(20, 89, 156);
        Color texto = Color.WHITE;
        botonClasificacion.setBackground(colorFondo);
        botonClasificacion.setForeground(texto);
        botonJugar.setBackground(colorFondo);
        botonJugar.setForeground(texto);
        botonSalir.setBackground(new Color(173, 28, 26));
        botonSalir.setForeground(texto);
        UIManager.put("Button.focus", new Color(0, 0, 0, 0));

        // 3. Aplicar hover y colores
        aplicarHover(botonClasificacion);
        aplicarHover(botonJugar);
        aplicarHover(botonSalir);
    }
    // Quita borde de enfoque feo

    private void aplicarHover(JButton boton) {
        Color original = boton.getBackground();
        boton.setOpaque(true);
        boton.setBorderPainted(false);

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(original.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(original); // vuelve al original
            }
        });
    }

    private void mostrarClasificacion() {
        Lista<String[]> filas = ManejoArchivo.mostrarClasificacion();

        if (filas.vacio()) {
            JOptionPane.showMessageDialog(ventana, "No hay datos para mostrar todavía.");
            return;
        }

        String[] columnas = { "Fecha", "Jugador", "Puntaje", "Ronda", "Resultado" };
        String[][] datos = new String[filas.tamanio()][5];

        for (int i = 0; i < filas.tamanio(); i++) {
            String[] partes = filas.dato(i);
            for (int j = 0; j < 5; j++) {
                datos[i][j] = (j < partes.length) ? partes[j] : "";
            }
        }

        JTable tabla = new JTable(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla.setFont(new Font("Consolas", Font.PLAIN, 14));
        tabla.setRowHeight(30);
        tabla.setShowGrid(false);
        tabla.setGridColor(new Color(230, 230, 230));
        tabla.setBackground(new Color(245, 245, 245));
        tabla.setSelectionBackground(new Color(200, 230, 255));
        tabla.setSelectionForeground(Color.BLACK);

        // Encabezado
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Consolas", Font.BOLD, 15));
        header.setBackground(new Color(56, 136, 214));
        header.setForeground(Color.WHITE);

        // Ancho de columnas
        tabla.getColumnModel().getColumn(0).setPreferredWidth(170); // Fecha (más ancho)
        tabla.getColumnModel().getColumn(1).setPreferredWidth(120); // Jugador
        tabla.getColumnModel().getColumn(2).setPreferredWidth(80);  // Puntaje
        tabla.getColumnModel().getColumn(3).setPreferredWidth(80);  // Ronda
        tabla.getColumnModel().getColumn(4).setPreferredWidth(100); // Resultado

        // Centrado de columnas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.setPreferredSize(new Dimension(520, 400));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Clasificación");
        titulo.setFont(new Font("Consolas", Font.BOLD, 40));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(new Color(20, 89, 156));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        JOptionPane.showMessageDialog(ventana, panel, "Tabla de Clasificación", JOptionPane.PLAIN_MESSAGE);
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
        ronda = 1;
        perdio = false;

        jugarRondas();
    }

    private void jugarRondas() {
        if (haJugado == true){
            JOptionPane.showMessageDialog(ventana, "Solo se puede jugar una vez, reinicie el programa para volver jugar");
            return;
        }

        if (ronda > 3 || perdio) {
            JOptionPane.showMessageDialog(ventana, perdio ? "Perdiste la partida" : "¡Ganaste las 3 rondas!");
            ManejoArchivo.guardarClasificacion(nombre, puntajeFinal, ronda, perdio);
            haJugado = true;
            return;
        }

        InterfazRondaGUI rondaGUI = new InterfazRondaGUI(mano, grafoSinergia, mazo, ronda, () -> {
            puntajeObtenido = mano.calcularPuntajeTotal();
            puntajeFinal = puntajeFinal.sumar(puntajeObtenido);

            ManejoArchivo.guardarResultadoRonda(nombre, ronda, mano.puntajeCartas(), mano.puntajeJokers(), puntajeFinal);

            NumeroGrande objetivo = new NumeroGrande("100").sumar(new NumeroGrande(String.valueOf(ronda * 50)));

            if (puntajeObtenido.comparar(objetivo) < 0) {
                perdio = true;
            } else {
                ronda++;
                mano = new Mano(mazo.repartir(10));
            }

            jugarRondas(); // siguiente ronda o fin del juego
        });

        rondaGUI.mostrar();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfazMenuGUI());
    }
}   
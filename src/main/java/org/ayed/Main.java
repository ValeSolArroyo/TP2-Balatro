package org.ayed;
import org.ayed.interfaz.InterfazMenuGUI;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new InterfazMenuGUI();
        });
    }
}

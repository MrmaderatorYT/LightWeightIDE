package com.lightweight.ide;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.lightweight.ide.ui.MainWindow;

import javax.swing.*;

/**
 * Головний клас LightWeight IDE
 */
public class Main {
    public static void main(String[] args) {
        // Встановлюємо темну тему FlatLaf (схожу на IntelliJ IDEA)
        try {
            UIManager.setLookAndFeel(new FlatDarculaLaf());
        } catch (Exception e) {
            System.err.println("Не вдалося встановити тему: " + e.getMessage());
        }

        // Запускаємо GUI в Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        });
    }
}


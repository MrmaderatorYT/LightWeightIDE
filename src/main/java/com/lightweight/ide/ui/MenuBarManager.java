package com.lightweight.ide.ui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;

/**
 * Менеджер меню IDE
 */
public class MenuBarManager {
    private JMenuBar menuBar;
    private MainWindow mainWindow;

    public MenuBarManager(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        createMenuBar();
    }

    private void createMenuBar() {
        menuBar = new JMenuBar();

        // Меню "Файл"
        JMenu fileMenu = new JMenu("Файл");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem newFileItem = new JMenuItem("Новий файл");
        newFileItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.META_DOWN_MASK));
        newFileItem.addActionListener(e -> createNewFile());
        fileMenu.add(newFileItem);

        JMenuItem openFileItem = new JMenuItem("Відкрити файл...");
        openFileItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.META_DOWN_MASK));
        openFileItem.addActionListener(e -> openFile());
        fileMenu.add(openFileItem);

        JMenuItem openFolderItem = new JMenuItem("Відкрити папку...");
        openFolderItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, 
            InputEvent.META_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        openFolderItem.addActionListener(e -> openFolder());
        fileMenu.add(openFolderItem);

        fileMenu.addSeparator();

        JMenuItem saveItem = new JMenuItem("Зберегти");
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.META_DOWN_MASK));
        saveItem.addActionListener(e -> mainWindow.getEditorTabPane().saveCurrentFile());
        fileMenu.add(saveItem);

        JMenuItem saveAllItem = new JMenuItem("Зберегти все");
        saveAllItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, 
            InputEvent.META_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        saveAllItem.addActionListener(e -> mainWindow.getEditorTabPane().saveAllFiles());
        fileMenu.add(saveAllItem);

        fileMenu.addSeparator();

        JMenuItem exitItem = new JMenuItem("Вихід");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.META_DOWN_MASK));
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);

        // Меню "Редагування"
        JMenu editMenu = new JMenu("Редагування");
        editMenu.setMnemonic(KeyEvent.VK_E);

        JMenuItem undoItem = new JMenuItem("Скасувати");
        undoItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.META_DOWN_MASK));
        undoItem.addActionListener(e -> performUndo());
        editMenu.add(undoItem);

        JMenuItem redoItem = new JMenuItem("Повторити");
        redoItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, 
            InputEvent.META_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        redoItem.addActionListener(e -> performRedo());
        editMenu.add(redoItem);

        editMenu.addSeparator();

        JMenuItem cutItem = new JMenuItem("Вирізати");
        cutItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.META_DOWN_MASK));
        cutItem.addActionListener(e -> performCut());
        editMenu.add(cutItem);

        JMenuItem copyItem = new JMenuItem("Копіювати");
        copyItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.META_DOWN_MASK));
        copyItem.addActionListener(e -> performCopy());
        editMenu.add(copyItem);

        JMenuItem pasteItem = new JMenuItem("Вставити");
        pasteItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.META_DOWN_MASK));
        pasteItem.addActionListener(e -> performPaste());
        editMenu.add(pasteItem);

        editMenu.addSeparator();

        JMenuItem selectAllItem = new JMenuItem("Виділити все");
        selectAllItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.META_DOWN_MASK));
        selectAllItem.addActionListener(e -> performSelectAll());
        editMenu.add(selectAllItem);

        JMenuItem findItem = new JMenuItem("Знайти...");
        findItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.META_DOWN_MASK));
        findItem.addActionListener(e -> performFind());
        editMenu.add(findItem);

        menuBar.add(editMenu);

        // Меню "Вигляд"
        JMenu viewMenu = new JMenu("Вигляд");
        viewMenu.setMnemonic(KeyEvent.VK_V);

        JCheckBoxMenuItem toggleFileExplorerItem = new JCheckBoxMenuItem("Файловий браузер", true);
        toggleFileExplorerItem.addActionListener(e -> toggleFileExplorer(toggleFileExplorerItem.isSelected()));
        viewMenu.add(toggleFileExplorerItem);

        menuBar.add(viewMenu);

        // Меню "Допомога"
        JMenu helpMenu = new JMenu("Допомога");
        helpMenu.setMnemonic(KeyEvent.VK_H);

        JMenuItem aboutItem = new JMenuItem("Про програму");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);

        menuBar.add(helpMenu);
    }

    private void createNewFile() {
        // Функціонал створення нового файлу реалізований в EditorTabPane
        String fileName = JOptionPane.showInputDialog(mainWindow,
            "Введіть ім'я файлу:",
            "Новий файл",
            JOptionPane.PLAIN_MESSAGE);

        if (fileName != null && !fileName.trim().isEmpty()) {
            File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);
            CodeEditor editor = new CodeEditor(tempFile, "");
            mainWindow.getEditorTabPane().openFile(tempFile);
        }
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Відкрити файл");

        File currentDir = mainWindow.getFileExplorer().getCurrentDirectory();
        if (currentDir != null) {
            chooser.setCurrentDirectory(currentDir);
        }

        int result = chooser.showOpenDialog(mainWindow);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            mainWindow.getEditorTabPane().openFile(file);
        }
    }

    private void openFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Відкрити папку");

        File currentDir = mainWindow.getFileExplorer().getCurrentDirectory();
        if (currentDir != null) {
            chooser.setCurrentDirectory(currentDir);
        }

        int result = chooser.showOpenDialog(mainWindow);
        if (result == JFileChooser.APPROVE_OPTION) {
            File dir = chooser.getSelectedFile();
            mainWindow.getFileExplorer().loadDirectory(dir);
        }
    }

    private void performUndo() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.undo();
        }
    }

    private void performRedo() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.redo();
        }
    }

    private void performCut() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.cut();
        }
    }

    private void performCopy() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.copy();
        }
    }

    private void performPaste() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.paste();
        }
    }

    private void performSelectAll() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.selectAll();
        }
    }

    private void performFind() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.find();
        }
    }

    private void toggleFileExplorer(boolean visible) {
        // TODO: Реалізувати показ/приховування файлового браузера
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(mainWindow,
            "LightWeight IDE v1.0.0\n\n" +
            "Легка та швидка IDE для розробки\n" +
            "Створена на Java з використанням Swing\n\n" +
            "© 2025",
            "Про програму",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public JMenuBar getMenuBar() {
        return menuBar;
    }
}


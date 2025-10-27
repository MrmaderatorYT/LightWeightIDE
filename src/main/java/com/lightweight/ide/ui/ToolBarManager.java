package com.lightweight.ide.ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Менеджер панелі інструментів
 */
public class ToolBarManager {
    private JToolBar toolBar;
    private MainWindow mainWindow;

    public ToolBarManager(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        createToolBar();
    }

    private void createToolBar() {
        toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setRollover(true);

        // Кнопка "Новий файл"
        JButton newFileBtn = createButton("Новий", "Створити новий файл");
        newFileBtn.addActionListener(e -> createNewFile());
        toolBar.add(newFileBtn);

        // Кнопка "Відкрити файл"
        JButton openFileBtn = createButton("Відкрити", "Відкрити файл");
        openFileBtn.addActionListener(e -> openFile());
        toolBar.add(openFileBtn);

        // Кнопка "Відкрити папку"
        JButton openFolderBtn = createButton("Папка", "Відкрити папку");
        openFolderBtn.addActionListener(e -> openFolder());
        toolBar.add(openFolderBtn);

        toolBar.addSeparator();

        // Кнопка "Зберегти"
        JButton saveBtn = createButton("Зберегти", "Зберегти файл");
        saveBtn.addActionListener(e -> mainWindow.getEditorTabPane().saveCurrentFile());
        toolBar.add(saveBtn);

        // Кнопка "Зберегти все"
        JButton saveAllBtn = createButton("Зберегти все", "Зберегти всі файли");
        saveAllBtn.addActionListener(e -> mainWindow.getEditorTabPane().saveAllFiles());
        toolBar.add(saveAllBtn);

        toolBar.addSeparator();

        // Кнопка "Скасувати"
        JButton undoBtn = createButton("↶", "Скасувати");
        undoBtn.addActionListener(e -> performUndo());
        toolBar.add(undoBtn);

        // Кнопка "Повторити"
        JButton redoBtn = createButton("↷", "Повторити");
        redoBtn.addActionListener(e -> performRedo());
        toolBar.add(redoBtn);

        toolBar.addSeparator();

        // Кнопка "Вирізати"
        JButton cutBtn = createButton("✂", "Вирізати");
        cutBtn.addActionListener(e -> performCut());
        toolBar.add(cutBtn);

        // Кнопка "Копіювати"
        JButton copyBtn = createButton("⧉", "Копіювати");
        copyBtn.addActionListener(e -> performCopy());
        toolBar.add(copyBtn);

        // Кнопка "Вставити"
        JButton pasteBtn = createButton("⎘", "Вставити");
        pasteBtn.addActionListener(e -> performPaste());
        toolBar.add(pasteBtn);

        toolBar.addSeparator();

        // Кнопка "Знайти"
        JButton findBtn = createButton("🔍", "Знайти");
        findBtn.addActionListener(e -> performFind());
        toolBar.add(findBtn);
    }

    private JButton createButton(String text, String tooltip) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFocusable(false);
        return button;
    }

    private void createNewFile() {
        String fileName = JOptionPane.showInputDialog(mainWindow,
            "Введіть ім'я файлу:",
            "Новий файл",
            JOptionPane.PLAIN_MESSAGE);

        if (fileName != null && !fileName.trim().isEmpty()) {
            File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);
            CodeEditor editor = new CodeEditor(tempFile, "");
            mainWindow.getEditorTabPane().getOpenEditors().put(tempFile, editor);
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

    private void performFind() {
        CodeEditor editor = mainWindow.getEditorTabPane().getCurrentEditor();
        if (editor != null) {
            editor.find();
        }
    }

    public JToolBar getToolBar() {
        return toolBar;
    }
}


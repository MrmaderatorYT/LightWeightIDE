package com.lightweight.ide.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Головне вікно IDE
 */
public class MainWindow extends JFrame {
    private FileExplorer fileExplorer;
    private EditorTabPane editorTabPane;
    private MenuBarManager menuBarManager;
    private ToolBarManager toolBarManager;
    private JPanel statusBar;
    private JLabel statusLabel;

    public MainWindow() {
        setTitle("LightWeight IDE");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
    }

    private void initializeComponents() {
        // Файловий браузер
        fileExplorer = new FileExplorer(this);

        // Панель з вкладками для редакторів
        editorTabPane = new EditorTabPane(this);

        // Меню
        menuBarManager = new MenuBarManager(this);
        setJMenuBar(menuBarManager.getMenuBar());

        // Панель інструментів
        toolBarManager = new ToolBarManager(this);

        // Статус-бар
        statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        statusLabel = new JLabel("Готово");
        statusBar.add(statusLabel, BorderLayout.WEST);
    }

    private void setupLayout() {
        // Головна панель
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Додаємо панель інструментів
        mainPanel.add(toolBarManager.getToolBar(), BorderLayout.NORTH);

        // SplitPane для файлового браузера та редактора
        JSplitPane splitPane = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            new JScrollPane(fileExplorer),
            editorTabPane
        );
        splitPane.setDividerLocation(250);
        splitPane.setOneTouchExpandable(true);

        mainPanel.add(splitPane, BorderLayout.CENTER);
        mainPanel.add(statusBar, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    public FileExplorer getFileExplorer() {
        return fileExplorer;
    }

    public EditorTabPane getEditorTabPane() {
        return editorTabPane;
    }

    public void setStatusText(String text) {
        statusLabel.setText(text);
    }

    public MenuBarManager getMenuBarManager() {
        return menuBarManager;
    }

    public ToolBarManager getToolBarManager() {
        return toolBarManager;
    }
}


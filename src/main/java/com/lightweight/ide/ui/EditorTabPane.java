package com.lightweight.ide.ui;

import com.lightweight.ide.util.FileManager;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Панель з вкладками для редагування файлів
 */
public class EditorTabPane extends JTabbedPane {
    private MainWindow mainWindow;
    private Map<File, CodeEditor> openEditors;
    private JPanel welcomePanel;

    public EditorTabPane(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.openEditors = new HashMap<>();

        setTabPlacement(JTabbedPane.TOP);
        setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        // Створюємо вітальну панель
        createWelcomePanel();
        addTab("Вітаємо", welcomePanel);
    }

    private void createWelcomePanel() {
        welcomePanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("LightWeight IDE");
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 32));
        welcomePanel.add(titleLabel, gbc);

        gbc.gridy++;
        JLabel subtitleLabel = new JLabel("Легка та швидка IDE для розробки");
        subtitleLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        welcomePanel.add(subtitleLabel, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(30, 10, 10, 10);
        JButton openProjectBtn = new JButton("Відкрити проект");
        openProjectBtn.setPreferredSize(new Dimension(200, 40));
        openProjectBtn.addActionListener(e -> {
            mainWindow.getFileExplorer().loadDirectory(
                new File(System.getProperty("user.home"))
            );
        });
        welcomePanel.add(openProjectBtn, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(10, 10, 10, 10);
        JButton newFileBtn = new JButton("Новий файл");
        newFileBtn.setPreferredSize(new Dimension(200, 40));
        newFileBtn.addActionListener(e -> createNewFile());
        welcomePanel.add(newFileBtn, gbc);
    }

    public void openFile(File file) {
        if (!file.exists() || !file.isFile()) {
            JOptionPane.showMessageDialog(this,
                "Файл не існує: " + file.getAbsolutePath(),
                "Помилка",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Якщо файл вже відкритий, переключаємось на нього
        if (openEditors.containsKey(file)) {
            CodeEditor editor = openEditors.get(file);
            setSelectedComponent(editor.getScrollPane());
            return;
        }

        try {
            // Читаємо вміст файлу
            String content = FileManager.readFile(file);

            // Створюємо новий редактор
            CodeEditor editor = new CodeEditor(file, content);
            openEditors.put(file, editor);

            // Видаляємо вітальну панель, якщо це перший файл
            if (getTabCount() == 1 && getComponentAt(0) == welcomePanel) {
                removeTabAt(0);
            }

            // Додаємо вкладку
            addTab(file.getName(), editor.getScrollPane());
            int index = getTabCount() - 1;
            setSelectedIndex(index);
            setTabComponentAt(index, createTabComponent(file.getName(), file));

            mainWindow.setStatusText("Відкрито: " + file.getAbsolutePath());

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Помилка читання файлу: " + e.getMessage(),
                "Помилка",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createTabComponent(String title, File file) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.setOpaque(false);

        JLabel label = new JLabel(title);
        panel.add(label);

        // Кнопка закриття
        JButton closeButton = new JButton("×");
        closeButton.setPreferredSize(new Dimension(20, 20));
        closeButton.setMargin(new Insets(0, 0, 0, 0));
        closeButton.setFocusable(false);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.addActionListener(e -> closeTab(file));

        panel.add(closeButton);

        return panel;
    }

    private void closeTab(File file) {
        CodeEditor editor = openEditors.get(file);
        if (editor != null) {
            // Перевіряємо, чи є незбережені зміни
            if (editor.isModified()) {
                int result = JOptionPane.showConfirmDialog(this,
                    "Файл " + file.getName() + " має незбережені зміни. Зберегти?",
                    "Незбережені зміни",
                    JOptionPane.YES_NO_CANCEL_OPTION);

                if (result == JOptionPane.YES_OPTION) {
                    saveFile(file);
                } else if (result == JOptionPane.CANCEL_OPTION) {
                    return;
                }
            }

            // Закриваємо вкладку
            remove(editor.getScrollPane());
            openEditors.remove(file);

            // Якщо всі вкладки закриті, показуємо вітальну панель
            if (getTabCount() == 0) {
                addTab("Вітаємо", welcomePanel);
            }
        }
    }

    public void saveCurrentFile() {
        Component selected = getSelectedComponent();
        if (selected == null || selected == welcomePanel) {
            return;
        }

        for (Map.Entry<File, CodeEditor> entry : openEditors.entrySet()) {
            if (entry.getValue().getScrollPane() == selected) {
                saveFile(entry.getKey());
                return;
            }
        }
    }

    private void saveFile(File file) {
        CodeEditor editor = openEditors.get(file);
        if (editor != null) {
            try {
                String content = editor.getText();
                FileManager.writeFile(file, content);
                editor.setModified(false);
                mainWindow.setStatusText("Збережено: " + file.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                    "Помилка збереження файлу: " + e.getMessage(),
                    "Помилка",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void saveAllFiles() {
        for (Map.Entry<File, CodeEditor> entry : openEditors.entrySet()) {
            if (entry.getValue().isModified()) {
                saveFile(entry.getKey());
            }
        }
    }

    private void createNewFile() {
        String fileName = JOptionPane.showInputDialog(this,
            "Введіть ім'я файлу:",
            "Новий файл",
            JOptionPane.PLAIN_MESSAGE);

        if (fileName != null && !fileName.trim().isEmpty()) {
            File tempFile = new File(System.getProperty("java.io.tmpdir"), fileName);
            CodeEditor editor = new CodeEditor(tempFile, "");
            openEditors.put(tempFile, editor);

            if (getTabCount() == 1 && getComponentAt(0) == welcomePanel) {
                removeTabAt(0);
            }

            addTab(fileName, editor.getScrollPane());
            int index = getTabCount() - 1;
            setSelectedIndex(index);
            setTabComponentAt(index, createTabComponent(fileName, tempFile));
        }
    }

    public CodeEditor getCurrentEditor() {
        Component selected = getSelectedComponent();
        if (selected == null || selected == welcomePanel) {
            return null;
        }

        for (CodeEditor editor : openEditors.values()) {
            if (editor.getScrollPane() == selected) {
                return editor;
            }
        }
        return null;
    }

    public Map<File, CodeEditor> getOpenEditors() {
        return openEditors;
    }
}


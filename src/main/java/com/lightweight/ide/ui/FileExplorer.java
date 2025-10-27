package com.lightweight.ide.ui;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.nio.file.Files;

/**
 * Файловий браузер для навігації по файловій системі
 */
public class FileExplorer extends JPanel {
    private JTree tree;
    private DefaultMutableTreeNode rootNode;
    private MainWindow mainWindow;
    private File currentDirectory;

    public FileExplorer(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new BorderLayout());

        // Створюємо дерево файлів
        rootNode = new DefaultMutableTreeNode("Проект");
        tree = new JTree(rootNode);
        tree.setShowsRootHandles(true);
        tree.setCellRenderer(new FileTreeCellRenderer());

        // Обробник подвійного кліку
        tree.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    DefaultMutableTreeNode node = (DefaultMutableTreeNode) 
                        tree.getLastSelectedPathComponent();
                    if (node != null) {
                        Object userObject = node.getUserObject();
                        if (userObject instanceof File) {
                            File file = (File) userObject;
                            if (file.isFile()) {
                                mainWindow.getEditorTabPane().openFile(file);
                            }
                        }
                    }
                }
            }
        });

        add(new JScrollPane(tree), BorderLayout.CENTER);

        // Панель кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton openFolderBtn = new JButton("Відкрити папку");
        openFolderBtn.addActionListener(e -> openFolder());
        buttonPanel.add(openFolderBtn);

        add(buttonPanel, BorderLayout.NORTH);
    }

    private void openFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Оберіть папку проекту");

        if (currentDirectory != null) {
            chooser.setCurrentDirectory(currentDirectory);
        }

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            loadDirectory(selectedDir);
        }
    }

    public void loadDirectory(File directory) {
        if (directory == null || !directory.isDirectory()) {
            return;
        }

        currentDirectory = directory;
        rootNode.removeAllChildren();
        rootNode.setUserObject(directory.getName());

        loadDirectoryRecursive(directory, rootNode);

        DefaultTreeModel model = (DefaultTreeModel) tree.getModel();
        model.reload();

        // Розгортаємо корінь
        tree.expandRow(0);

        mainWindow.setStatusText("Відкрито: " + directory.getAbsolutePath());
    }

    private void loadDirectoryRecursive(File directory, DefaultMutableTreeNode parentNode) {
        File[] files = directory.listFiles();
        if (files == null) return;

        // Спочатку додаємо папки, потім файли
        for (File file : files) {
            if (file.isHidden() || file.getName().startsWith(".")) {
                continue;
            }
            if (file.isDirectory()) {
                DefaultMutableTreeNode dirNode = new DefaultMutableTreeNode(file);
                parentNode.add(dirNode);
                loadDirectoryRecursive(file, dirNode);
            }
        }

        for (File file : files) {
            if (file.isHidden() || file.getName().startsWith(".")) {
                continue;
            }
            if (file.isFile()) {
                DefaultMutableTreeNode fileNode = new DefaultMutableTreeNode(file);
                parentNode.add(fileNode);
            }
        }
    }

    public File getCurrentDirectory() {
        return currentDirectory;
    }

    /**
     * Кастомний рендерер для відображення іконок файлів та папок
     */
    private static class FileTreeCellRenderer extends DefaultTreeCellRenderer {
        private Icon folderIcon;
        private Icon fileIcon;
        private Icon javaIcon;
        private Icon xmlIcon;

        public FileTreeCellRenderer() {
            folderIcon = UIManager.getIcon("Tree.closedIcon");
            fileIcon = UIManager.getIcon("FileView.fileIcon");
            // Можна додати кастомні іконки для різних типів файлів
        }

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value,
                boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus) {
            
            super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);

            DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
            Object userObject = node.getUserObject();

            if (userObject instanceof File) {
                File file = (File) userObject;
                setText(file.getName());

                if (file.isDirectory()) {
                    setIcon(expanded ? UIManager.getIcon("Tree.openIcon") : folderIcon);
                } else {
                    String name = file.getName().toLowerCase();
                    if (name.endsWith(".java")) {
                        setIcon(fileIcon); // Можна додати спеціальну іконку для Java
                    } else if (name.endsWith(".xml") || name.endsWith(".html")) {
                        setIcon(fileIcon);
                    } else {
                        setIcon(fileIcon);
                    }
                }
            }

            return this;
        }
    }
}


package com.lightweight.ide.util;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Клас для управління останніми відкритими файлами
 */
public class RecentFiles {
    private static final String RECENT_FILES_FILE = System.getProperty("user.home") + 
        File.separator + ".lightweightide" + File.separator + "recent.txt";
    
    private LinkedList<String> recentFiles;
    private int maxRecentFiles;
    private static RecentFiles instance;

    private RecentFiles() {
        maxRecentFiles = Settings.getInstance().getRecentFilesMax();
        recentFiles = new LinkedList<>();
        loadRecentFiles();
    }

    public static RecentFiles getInstance() {
        if (instance == null) {
            instance = new RecentFiles();
        }
        return instance;
    }

    /**
     * Завантажує список останніх файлів
     */
    private void loadRecentFiles() {
        File file = new File(RECENT_FILES_FILE);
        
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    File recentFile = new File(line.trim());
                    if (recentFile.exists()) {
                        recentFiles.add(line.trim());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Не вдалося завантажити останні файли: " + e.getMessage());
        }
    }

    /**
     * Зберігає список останніх файлів
     */
    private void saveRecentFiles() {
        File file = new File(RECENT_FILES_FILE);
        File dir = file.getParentFile();
        
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String path : recentFiles) {
                writer.write(path);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Не вдалося зберегти останні файли: " + e.getMessage());
        }
    }

    /**
     * Додає файл до списку останніх
     */
    public void addRecentFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }

        String path = file.getAbsolutePath();

        // Видаляємо файл, якщо він вже є в списку
        recentFiles.remove(path);

        // Додаємо файл на початок списку
        recentFiles.addFirst(path);

        // Обмежуємо розмір списку
        while (recentFiles.size() > maxRecentFiles) {
            recentFiles.removeLast();
        }

        saveRecentFiles();
    }

    /**
     * Отримує список останніх файлів
     */
    public List<File> getRecentFiles() {
        List<File> files = new ArrayList<>();
        
        for (String path : recentFiles) {
            File file = new File(path);
            if (file.exists()) {
                files.add(file);
            }
        }

        return files;
    }

    /**
     * Видаляє файл зі списку останніх
     */
    public void removeRecentFile(File file) {
        if (file == null) {
            return;
        }

        recentFiles.remove(file.getAbsolutePath());
        saveRecentFiles();
    }

    /**
     * Очищає список останніх файлів
     */
    public void clearRecentFiles() {
        recentFiles.clear();
        saveRecentFiles();
    }

    /**
     * Перевіряє, чи є список порожнім
     */
    public boolean isEmpty() {
        return recentFiles.isEmpty();
    }

    /**
     * Отримує кількість останніх файлів
     */
    public int size() {
        return recentFiles.size();
    }

    /**
     * Оновлює максимальну кількість файлів
     */
    public void setMaxRecentFiles(int max) {
        this.maxRecentFiles = max;
        
        // Обрізаємо список, якщо потрібно
        while (recentFiles.size() > maxRecentFiles) {
            recentFiles.removeLast();
        }
        
        saveRecentFiles();
    }
}


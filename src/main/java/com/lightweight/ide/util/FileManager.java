package com.lightweight.ide.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Утилітний клас для роботи з файлами
 */
public class FileManager {

    /**
     * Читає вміст файлу
     */
    public static String readFile(File file) throws IOException {
        if (!file.exists() || !file.isFile()) {
            throw new FileNotFoundException("Файл не знайдено: " + file.getAbsolutePath());
        }

        Path path = Paths.get(file.getAbsolutePath());
        byte[] bytes = Files.readAllBytes(path);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    /**
     * Записує вміст у файл
     */
    public static void writeFile(File file, String content) throws IOException {
        // Створюємо батьківську директорію, якщо вона не існує
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        Path path = Paths.get(file.getAbsolutePath());
        Files.write(path, content.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Перевіряє, чи є файл текстовим
     */
    public static boolean isTextFile(File file) {
        if (!file.exists() || !file.isFile()) {
            return false;
        }

        String name = file.getName().toLowerCase();

        // Перевіряємо популярні текстові розширення
        String[] textExtensions = {
            ".txt", ".java", ".py", ".js", ".ts", ".jsx", ".tsx",
            ".c", ".cpp", ".h", ".hpp", ".cs", ".php", ".rb",
            ".go", ".rs", ".swift", ".kt", ".scala",
            ".html", ".htm", ".css", ".scss", ".less",
            ".xml", ".json", ".yaml", ".yml", ".toml",
            ".md", ".markdown", ".rst",
            ".sql", ".sh", ".bash", ".zsh",
            ".properties", ".conf", ".config", ".ini",
            ".gradle", ".maven", ".pom"
        };

        for (String ext : textExtensions) {
            if (name.endsWith(ext)) {
                return true;
            }
        }

        // Спробуємо прочитати перші байти файлу
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[512];
            int bytesRead = fis.read(buffer);

            if (bytesRead == -1) {
                return true; // Порожній файл вважаємо текстовим
            }

            // Перевіряємо на наявність нульових байтів (ознака бінарного файлу)
            for (int i = 0; i < bytesRead; i++) {
                if (buffer[i] == 0) {
                    return false;
                }
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Отримує розширення файлу
     */
    public static String getFileExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf('.');
        if (lastDot > 0 && lastDot < name.length() - 1) {
            return name.substring(lastDot + 1);
        }
        return "";
    }

    /**
     * Отримує розмір файлу у зручному форматі
     */
    public static String getFormattedFileSize(File file) {
        long size = file.length();
        
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }

    /**
     * Створює резервну копію файлу
     */
    public static void createBackup(File file) throws IOException {
        if (!file.exists()) {
            return;
        }

        String backupName = file.getName() + ".bak";
        File backupFile = new File(file.getParentFile(), backupName);
        
        Files.copy(file.toPath(), backupFile.toPath());
    }
}


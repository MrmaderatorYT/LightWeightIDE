package com.lightweight.ide.util;

import java.io.*;
import java.util.Properties;

/**
 * Клас для управління налаштуваннями IDE
 */
public class Settings {
    private static final String SETTINGS_FILE = System.getProperty("user.home") + 
        File.separator + ".lightweightide" + File.separator + "settings.properties";
    
    private Properties properties;
    private static Settings instance;

    private Settings() {
        properties = new Properties();
        loadSettings();
    }

    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    /**
     * Завантажує налаштування з файлу
     */
    private void loadSettings() {
        File settingsFile = new File(SETTINGS_FILE);
        
        if (settingsFile.exists()) {
            try (FileInputStream fis = new FileInputStream(settingsFile)) {
                properties.load(fis);
            } catch (IOException e) {
                System.err.println("Не вдалося завантажити налаштування: " + e.getMessage());
                setDefaultSettings();
            }
        } else {
            setDefaultSettings();
        }
    }

    /**
     * Встановлює налаштування за замовчуванням
     */
    private void setDefaultSettings() {
        properties.setProperty("theme", "dark");
        properties.setProperty("font.name", "Monospaced");
        properties.setProperty("font.size", "14");
        properties.setProperty("tab.size", "4");
        properties.setProperty("line.numbers", "true");
        properties.setProperty("code.folding", "true");
        properties.setProperty("auto.indent", "true");
        properties.setProperty("recent.files.max", "10");
        properties.setProperty("autosave.enabled", "false");
        properties.setProperty("autosave.interval", "30");
        
        saveSettings();
    }

    /**
     * Зберігає налаштування у файл
     */
    public void saveSettings() {
        File settingsFile = new File(SETTINGS_FILE);
        File settingsDir = settingsFile.getParentFile();
        
        // Створюємо директорію, якщо її немає
        if (!settingsDir.exists()) {
            settingsDir.mkdirs();
        }
        
        try (FileOutputStream fos = new FileOutputStream(settingsFile)) {
            properties.store(fos, "LightWeight IDE Settings");
        } catch (IOException e) {
            System.err.println("Не вдалося зберегти налаштування: " + e.getMessage());
        }
    }

    // Getter методи
    
    public String getTheme() {
        return properties.getProperty("theme", "dark");
    }

    public String getFontName() {
        return properties.getProperty("font.name", "Monospaced");
    }

    public int getFontSize() {
        return Integer.parseInt(properties.getProperty("font.size", "14"));
    }

    public int getTabSize() {
        return Integer.parseInt(properties.getProperty("tab.size", "4"));
    }

    public boolean isLineNumbersEnabled() {
        return Boolean.parseBoolean(properties.getProperty("line.numbers", "true"));
    }

    public boolean isCodeFoldingEnabled() {
        return Boolean.parseBoolean(properties.getProperty("code.folding", "true"));
    }

    public boolean isAutoIndentEnabled() {
        return Boolean.parseBoolean(properties.getProperty("auto.indent", "true"));
    }

    public int getRecentFilesMax() {
        return Integer.parseInt(properties.getProperty("recent.files.max", "10"));
    }

    public boolean isAutosaveEnabled() {
        return Boolean.parseBoolean(properties.getProperty("autosave.enabled", "false"));
    }

    public int getAutosaveInterval() {
        return Integer.parseInt(properties.getProperty("autosave.interval", "30"));
    }

    public String getLastOpenedDirectory() {
        return properties.getProperty("last.opened.directory", System.getProperty("user.home"));
    }

    // Setter методи

    public void setTheme(String theme) {
        properties.setProperty("theme", theme);
    }

    public void setFontName(String fontName) {
        properties.setProperty("font.name", fontName);
    }

    public void setFontSize(int fontSize) {
        properties.setProperty("font.size", String.valueOf(fontSize));
    }

    public void setTabSize(int tabSize) {
        properties.setProperty("tab.size", String.valueOf(tabSize));
    }

    public void setLineNumbersEnabled(boolean enabled) {
        properties.setProperty("line.numbers", String.valueOf(enabled));
    }

    public void setCodeFoldingEnabled(boolean enabled) {
        properties.setProperty("code.folding", String.valueOf(enabled));
    }

    public void setAutoIndentEnabled(boolean enabled) {
        properties.setProperty("auto.indent", String.valueOf(enabled));
    }

    public void setRecentFilesMax(int max) {
        properties.setProperty("recent.files.max", String.valueOf(max));
    }

    public void setAutosaveEnabled(boolean enabled) {
        properties.setProperty("autosave.enabled", String.valueOf(enabled));
    }

    public void setAutosaveInterval(int interval) {
        properties.setProperty("autosave.interval", String.valueOf(interval));
    }

    public void setLastOpenedDirectory(String directory) {
        properties.setProperty("last.opened.directory", directory);
    }

    /**
     * Скидає всі налаштування до значень за замовчуванням
     */
    public void resetToDefaults() {
        properties.clear();
        setDefaultSettings();
    }

    /**
     * Отримує довільне налаштування
     */
    public String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Встановлює довільне налаштування
     */
    public void set(String key, String value) {
        properties.setProperty(key, value);
    }
}


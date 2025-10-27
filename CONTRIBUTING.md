# Посібник для розробників - LightWeight IDE

## Архітектура проекту

### Загальна структура

LightWeight IDE побудована за принципом MVC (Model-View-Controller):

- **Model** - `util/FileManager.java` - робота з файловою системою
- **View** - пакет `ui/` - всі UI компоненти
- **Controller** - логіка взаємодії в класах `*Manager.java`

### Основні компоненти

#### 1. Main.java
Точка входу в додаток. Ініціалізує тему FlatLaf та запускає MainWindow.

```java
public static void main(String[] args) {
    UIManager.setLookAndFeel(new FlatDarculaLaf());
    SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
}
```

#### 2. MainWindow.java
Головне вікно IDE. Координує роботу всіх компонентів:

- FileExplorer (ліва панель)
- EditorTabPane (центральна частина)
- MenuBarManager (меню)
- ToolBarManager (панель інструментів)
- StatusBar (статус-бар внизу)

#### 3. FileExplorer.java
Файловий браузер з деревовидною структурою:

- Відображення структури проекту
- Навігація по папках
- Відкриття файлів подвійним кліком
- Кастомний рендерер для іконок файлів

#### 4. EditorTabPane.java
Менеджер вкладок для редакторів:

- Відкриття/закриття вкладок
- Перевірка незбережених змін
- Збереження файлів
- Управління станом редакторів

#### 5. CodeEditor.java
Редактор коду з використанням RSyntaxTextArea:

- Підсвічування синтаксису
- Нумерація рядків
- Згортання коду
- Автовідступи
- Відстеження змін

#### 6. MenuBarManager.java
Управління меню IDE:

- Файл (новий, відкрити, зберегти, вихід)
- Редагування (скасувати, повторити, копіювати, вставити)
- Вигляд (налаштування інтерфейсу)
- Допомога (про програму)

#### 7. ToolBarManager.java
Панель інструментів з кнопками швидкого доступу.

#### 8. FileManager.java
Утилітний клас для роботи з файлами:

- Читання/запис файлів
- Визначення типу файлу
- Форматування розміру файлів
- Створення резервних копій

## Використані бібліотеки

### FlatLaf (3.2.5)
Сучасний Look and Feel для Swing:

```java
UIManager.setLookAndFeel(new FlatDarculaLaf());
```

Теми:
- `FlatDarculaLaf` - темна тема (використовується)
- `FlatLightLaf` - світла тема
- `FlatIntelliJLaf` - стиль IntelliJ IDEA
- `FlatDarkLaf` - темна тема

### RSyntaxTextArea (3.3.4)
Компонент для редагування коду:

```java
RSyntaxTextArea textArea = new RSyntaxTextArea();
textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVA);
textArea.setCodeFoldingEnabled(true);
```

Можливості:
- Підсвічування синтаксису для 50+ мов
- Нумерація рядків
- Згортання коду
- Автодоповнення
- Підсвічування дужок

## Додавання нових функцій

### Додавання підтримки нової мови програмування

1. Відкрийте `CodeEditor.java`
2. Знайдіть метод `setSyntaxStyleByExtension()`
3. Додайте новий case:

```java
case "newext":
    textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_NEWLANG);
    break;
```

### Додавання нового пункту меню

1. Відкрийте `MenuBarManager.java`
2. В методі `createMenuBar()` додайте новий item:

```java
JMenuItem newItem = new JMenuItem("Нова функція");
newItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.META_DOWN_MASK));
newItem.addActionListener(e -> performNewAction());
menu.add(newItem);
```

3. Реалізуйте метод `performNewAction()`.

### Додавання нової кнопки на панель інструментів

1. Відкрийте `ToolBarManager.java`
2. В методі `createToolBar()` додайте нову кнопку:

```java
JButton newBtn = createButton("Текст", "Підказка");
newBtn.addActionListener(e -> performNewAction());
toolBar.add(newBtn);
```

### Розширення функціоналу редактора

Приклад додавання автозбереження:

```java
// В CodeEditor.java
private Timer autoSaveTimer;

public CodeEditor(File file, String content) {
    // ... існуючий код ...
    
    // Автозбереження кожні 30 секунд
    autoSaveTimer = new Timer(30000, e -> autoSave());
    autoSaveTimer.start();
}

private void autoSave() {
    if (isModified()) {
        try {
            FileManager.writeFile(file, getText());
            setModified(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

## Coding Standards

### Найменування

- **Класи**: PascalCase (`MainWindow`, `CodeEditor`)
- **Методи**: camelCase (`openFile`, `saveCurrentFile`)
- **Змінні**: camelCase (`textArea`, `currentDirectory`)
- **Константи**: UPPER_SNAKE_CASE (`MAX_FILE_SIZE`, `DEFAULT_ENCODING`)

### Документація

Додавайте JavaDoc коментарі для класів та публічних методів:

```java
/**
 * Відкриває файл у новій вкладці редактора.
 * 
 * @param file файл для відкриття
 * @throws IOException якщо файл не може бути прочитаний
 */
public void openFile(File file) throws IOException {
    // ...
}
```

### Обробка помилок

Завжди обробляйте винятки та показуйте зрозумілі повідомлення:

```java
try {
    FileManager.writeFile(file, content);
} catch (IOException e) {
    JOptionPane.showMessageDialog(this,
        "Помилка збереження файлу: " + e.getMessage(),
        "Помилка",
        JOptionPane.ERROR_MESSAGE);
}
```

## Тестування

### Ручне тестування

1. Запустіть IDE
2. Протестуйте всі пункти меню
3. Перевірте відкриття/збереження файлів
4. Перевірте роботу з різними типами файлів
5. Тестуйте граничні випадки (великі файли, спеціальні символи тощо)

### Чеклист перед комітом

- [ ] Код компілюється без помилок
- [ ] Немає попереджень від компілятора
- [ ] Додано JavaDoc коментарі
- [ ] Протестовано базові функції
- [ ] Оновлена документація (якщо потрібно)

## Збірка проекту

### Розробка

```bash
# Збірка
./gradlew build

# Запуск
./gradlew run

# Очищення
./gradlew clean
```

### Релізна збірка

```bash
# Створення JAR
./gradlew jar

# JAR буде в build/libs/LightWeightIDE-1.0.0.jar
```

### Налагодження

Запуск з налагодженням через IntelliJ IDEA:

1. Відкрийте проект в IDEA
2. Run → Edit Configurations
3. Додайте нову Application конфігурацію
4. Main class: `com.lightweight.ide.Main`
5. Run → Debug

## Ідеї для покращень

### Високий пріоритет
- [ ] Інтеграція з Git (статус файлів, commit, push)
- [ ] Пошук та заміна по проекту
- [ ] Налаштування (шрифт, розмір, тема)
- [ ] Останні відкриті файли/проекти

### Середній пріоритет
- [ ] Плагінна система
- [ ] Автодоповнення коду
- [ ] Інтегрований термінал
- [ ] Підтримка множинної вибірки (multi-cursor)
- [ ] Рефакторинг (перейменування)

### Низький пріоритет
- [ ] Інтеграція з debugger
- [ ] Профілювання коду
- [ ] Візуальний дизайнер форм
- [ ] Підтримка віддалених файлів (FTP, SSH)

## Troubleshooting для розробників

### Проблеми з компіляцією

**Помилка**: `Could not resolve dependencies`

**Рішення**: Перевірте інтернет-з'єднання та виконайте:
```bash
./gradlew --refresh-dependencies build
```

**Помилка**: `Compilation failed`

**Рішення**: Перевірте версію Java:
```bash
java -version  # Має бути 11+
```

### Проблеми з темою

Якщо тема не завантажується, перевірте:

```java
try {
    UIManager.setLookAndFeel(new FlatDarculaLaf());
} catch (Exception e) {
    e.printStackTrace();
    // Fallback до системної теми
    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
}
```

## Контакти та підтримка

Якщо у вас виникли питання або пропозиції:

1. Створіть Issue в репозиторії
2. Опишіть проблему детально
3. Додайте скріншоти (якщо можливо)
4. Вкажіть версію Java та ОС

---

**Дякуємо за внесок у розвиток LightWeight IDE!** 🎉


# LightWeight IDE

Легка та швидка IDE для розробки, створена на Java з використанням Swing.

## Особливості

- 🎨 **Сучасний темний інтерфейс** - схожий на JetBrains IDEs з використанням FlatLaf
- 📁 **Файловий браузер** - зручна навігація по проекту
- ✏️ **Редактор коду з підсвічуванням синтаксису** - підтримка багатьох мов програмування
- 📑 **Вкладки** - одночасна робота з кількома файлами
- ⌨️ **Гарячі клавіші** - швидка робота з кодом
- 💾 **Автоматичне збереження** - попередження про незбережені зміни
- 🔍 **Пошук** - швидкий пошук по тексту

## Підтримувані мови програмування

- Java
- JavaScript/TypeScript
- Python
- C/C++
- C#
- HTML/CSS
- XML/JSON
- SQL
- Shell Scripts
- Markdown
- YAML
- Gradle
- та інші...

## Вимоги

- Java 11 або вище
- Gradle (опціонально, є wrapper)

## Встановлення та запуск

### Варіант 1: Через Gradle Wrapper (рекомендується)

```bash
# Збірка проекту
./gradlew build

# Запуск
./gradlew run
```

### Варіант 2: Створення JAR файлу

```bash
# Створення виконуваного JAR
./gradlew jar

# Запуск JAR
java -jar build/libs/LightWeightIDE-1.0.0.jar
```

### Варіант 3: Через IDE

1. Відкрийте проект в IntelliJ IDEA або іншій Java IDE
2. Імпортуйте як Gradle проект
3. Запустіть клас `com.lightweight.ide.Main`

## Гарячі клавіші

### Файл
- `Cmd/Ctrl + N` - Новий файл
- `Cmd/Ctrl + O` - Відкрити файл
- `Cmd/Ctrl + Shift + O` - Відкрити папку
- `Cmd/Ctrl + S` - Зберегти
- `Cmd/Ctrl + Shift + S` - Зберегти все
- `Cmd/Ctrl + Q` - Вихід

### Редагування
- `Cmd/Ctrl + Z` - Скасувати
- `Cmd/Ctrl + Shift + Z` - Повторити
- `Cmd/Ctrl + X` - Вирізати
- `Cmd/Ctrl + C` - Копіювати
- `Cmd/Ctrl + V` - Вставити
- `Cmd/Ctrl + A` - Виділити все
- `Cmd/Ctrl + F` - Знайти

## Структура проекту

```
LightWeightIDE/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── lightweight/
│       │           └── ide/
│       │               ├── Main.java              # Точка входу
│       │               ├── ui/                    # UI компоненти
│       │               │   ├── MainWindow.java
│       │               │   ├── FileExplorer.java
│       │               │   ├── EditorTabPane.java
│       │               │   ├── CodeEditor.java
│       │               │   ├── MenuBarManager.java
│       │               │   └── ToolBarManager.java
│       │               └── util/                  # Утиліти
│       │                   └── FileManager.java
│       └── resources/
├── build.gradle                                   # Gradle конфігурація
├── settings.gradle
└── README.md
```

## Використані бібліотеки

- **FlatLaf** (3.2.5) - Сучасний Look and Feel для Swing
- **RSyntaxTextArea** (3.3.4) - Підсвічування синтаксису та функції редактора

## Розробка

### Додавання нових функцій

1. Клонуйте репозиторій
2. Створіть нову гілку для вашої функції
3. Внесіть зміни
4. Протестуйте
5. Створіть Pull Request

### Додавання підтримки нової мови

Відредагуйте метод `setSyntaxStyleByExtension` в класі `CodeEditor.java`:

```java
case "newext":
    textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_NEWLANG);
    break;
```

## Плани на майбутнє

- [ ] Інтеграція з Git
- [ ] Плагінна система
- [ ] Автодоповнення коду
- [ ] Інтегрований термінал
- [ ] Підтримка debugger
- [ ] Рефакторинг коду
- [ ] Множинна вибірка (multi-cursor)
- [ ] Міні-карта коду

## Ліцензія

MIT License

Створено з ❤️ для розробників, які цінують простоту та швидкість.


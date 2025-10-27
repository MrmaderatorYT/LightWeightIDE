#!/bin/bash

# Інсталяційний скрипт для LightWeight IDE

echo "================================================"
echo "  LightWeight IDE - Інсталяція"
echo "================================================"
echo ""

# Перевірка Java
echo "🔍 Перевірка Java..."
if ! command -v java &> /dev/null; then
    echo "❌ Java не знайдена!"
    echo "   Встановіть Java 11 або вище з:"
    echo "   - https://adoptium.net/"
    echo "   - https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | awk -F '.' '{print $1}')
echo "✅ Знайдено Java $JAVA_VERSION"

if [ "$JAVA_VERSION" -lt 11 ]; then
    echo "❌ Потрібна Java 11 або вище. Поточна версія: $JAVA_VERSION"
    exit 1
fi

echo ""

# Збірка проекту
echo "📦 Збірка проекту..."
./gradlew build --no-daemon

if [ $? -ne 0 ]; then
    echo "❌ Помилка збірки проекту!"
    exit 1
fi

echo "✅ Проект успішно зібрано"
echo ""

# Створення директорії для інсталяції
INSTALL_DIR="$HOME/.local/share/LightWeightIDE"
echo "📁 Створення директорії інсталяції: $INSTALL_DIR"
mkdir -p "$INSTALL_DIR"

# Копіювання JAR файлу
echo "📋 Копіювання файлів..."
cp build/libs/LightWeightIDE-1.0.0.jar "$INSTALL_DIR/"

# Створення скрипту запуску
echo "🔧 Створення скрипту запуску..."
cat > "$INSTALL_DIR/lightweightide" << 'EOF'
#!/bin/bash
java -jar "$HOME/.local/share/LightWeightIDE/LightWeightIDE-1.0.0.jar" "$@"
EOF

chmod +x "$INSTALL_DIR/lightweightide"

# Створення symlink
BIN_DIR="$HOME/.local/bin"
mkdir -p "$BIN_DIR"

if [ -L "$BIN_DIR/lightweightide" ]; then
    rm "$BIN_DIR/lightweightide"
fi

ln -s "$INSTALL_DIR/lightweightide" "$BIN_DIR/lightweightide"

echo "✅ Скрипт запуску створено"
echo ""

# Перевірка PATH
if [[ ":$PATH:" != *":$BIN_DIR:"* ]]; then
    echo "⚠️  Увага! $BIN_DIR не в PATH"
    echo "   Додайте наступний рядок до ~/.bashrc або ~/.zshrc:"
    echo "   export PATH=\"\$HOME/.local/bin:\$PATH\""
    echo ""
fi

# Створення desktop entry (для Linux)
if [[ "$OSTYPE" == "linux-gnu"* ]]; then
    DESKTOP_DIR="$HOME/.local/share/applications"
    mkdir -p "$DESKTOP_DIR"
    
    cat > "$DESKTOP_DIR/lightweightide.desktop" << EOF
[Desktop Entry]
Version=1.0
Type=Application
Name=LightWeight IDE
Comment=Легка та швидка IDE для розробки
Exec=$BIN_DIR/lightweightide
Terminal=false
Categories=Development;IDE;
EOF
    
    echo "✅ Desktop entry створено"
fi

echo ""
echo "================================================"
echo "  ✨ Інсталяція завершена успішно! ✨"
echo "================================================"
echo ""
echo "Для запуску введіть:"
echo "  lightweightide"
echo ""
echo "або використовуйте:"
echo "  ./run.sh"
echo ""
echo "Приємної роботи! 🚀"


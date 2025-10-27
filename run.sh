#!/bin/bash

# Скрипт запуску LightWeight IDE для Linux/macOS

echo "Запуск LightWeight IDE..."

# Перевірка Java
if ! command -v java &> /dev/null; then
    echo "❌ Java не знайдена. Встановіть Java 11 або вище."
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | awk -F '.' '{print $1}')
if [ "$JAVA_VERSION" -lt 11 ]; then
    echo "❌ Потрібна Java 11 або вище. Поточна версія: $JAVA_VERSION"
    exit 1
fi

# Перевірка наявності JAR файлу
JAR_FILE="build/libs/LightWeightIDE-1.0.0.jar"

if [ ! -f "$JAR_FILE" ]; then
    echo "📦 JAR файл не знайдено. Збираю проект..."
    ./gradlew build
    
    if [ $? -ne 0 ]; then
        echo "❌ Помилка збірки проекту"
        exit 1
    fi
fi

# Запуск IDE
echo "🚀 Запускаю IDE..."
java -jar "$JAR_FILE"


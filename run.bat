@echo off
REM Скрипт запуску LightWeight IDE для Windows

echo Запуск LightWeight IDE...

REM Перевірка Java
where java >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo Помилка: Java не знайдена. Встановіть Java 11 або вище.
    pause
    exit /b 1
)

REM Перевірка наявності JAR файлу
set JAR_FILE=build\libs\LightWeightIDE-1.0.0.jar

if not exist "%JAR_FILE%" (
    echo JAR файл не знайдено. Збираю проект...
    call gradlew.bat build
    
    if %ERRORLEVEL% neq 0 (
        echo Помилка збірки проекту
        pause
        exit /b 1
    )
)

REM Запуск IDE
echo Запускаю IDE...
java -jar "%JAR_FILE%"


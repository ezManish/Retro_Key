@echo off
echo ==========================================
echo RetroKey - Native Packaging Script
echo ==========================================

echo [1/3] Cleaning and Building Project...
call mvn clean package
if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b %errorlevel%
)

echo [2/3] Creating Native Installer with jpackage...
echo Note: This requires JDK 17+ installed and added to PATH.

set INPUT_JAR=target\RetroKey-desktop.jar
set APP_NAME=RetroKey
set APP_VERSION=1.0.0
set MAIN_CLASS=com.retrokey.gui.MainFrame

rem Check if jar exists
if not exist "%INPUT_JAR%" (
    echo Error: %INPUT_JAR% not found!
    pause
    exit /b 1
)

rem Run jpackage
rem --win-dir-chooser adds a "Choose Install Location" screen
rem --win-menu adds it to Start Menu
rem --win-shortcut adds a desktop shortcut
jpackage ^
  --name "%APP_NAME%" ^
  --input target ^
  --main-jar "RetroKey-desktop.jar" ^
  --main-class "%MAIN_CLASS%" ^
  --type exe ^
  --app-version "%APP_VERSION%" ^
  --win-dir-chooser ^
  --win-menu ^
  --win-shortcut ^
  --dest target\installer

if %errorlevel% neq 0 (
    echo jpackage failed! Make sure you have WiX Toolset installed if creating MSI/EXE (though EXE usually works with just JDK on newer versions).
    pause
    exit /b %errorlevel%
)

echo ==========================================
echo SUCCESS! Installer created at:
echo target\installer\%APP_NAME%-%APP_VERSION%.exe
echo ==========================================
pause

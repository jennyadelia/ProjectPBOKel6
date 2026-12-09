@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist lib\*.jar (
  echo [ERROR] Taruh file MySQL Connector/J ^(.jar^) di folder lib\ terlebih dahulu.
  pause & exit /b 1
)
if not exist build\classes mkdir build\classes
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -cp "lib\*" -d build\classes @sources.txt
if errorlevel 1 ( echo [ERROR] Kompilasi gagal. & del sources.txt & pause & exit /b 1 )
del sources.txt
java -cp "build\classes;lib\*" view.MainView

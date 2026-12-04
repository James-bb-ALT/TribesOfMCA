@echo off
cd /d "%~dp0\.."
python tools\launch_interactive_modpack.py --prepare-only
if errorlevel 1 pause & exit /b 1
start "TribesOfMCA Modpack 1.20.1" "C:\Users\victo\.jdks\temurin-17\bin\java.exe" "@%TEMP%\tribesofmca-interactive-playtest\launch.args"

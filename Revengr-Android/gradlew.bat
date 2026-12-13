@echo off
where gradle >nul 2>nul
if %ERRORLEVEL% EQU 0 (gradle %*) else (echo Install Gradle 8.10.2 or use Android Studio. & exit /b 1)

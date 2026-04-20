@echo off
echo Starting Banking Management System...
echo Note: On the first run, Maven will download necessary dependencies in the background. Please wait.

call mvnw.cmd clean compile javafx:run

if %errorlevel% neq 0 (
    echo.
    echo An error occurred while running the application.
)

pause

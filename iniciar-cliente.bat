@echo off
REM ============================================================
REM Inicia UN CLIENTE del chat RMI con interfaz JavaFX.
REM Ejecutar DESPUES de que el servidor este corriendo.
REM Podes abrir multiples clientes ejecutando este script varias veces.
REM ============================================================

SET JAVAFX_LIB=C:\javafx-sdk-17\lib

java --module-path "%JAVAFX_LIB%" ^
     --add-modules javafx.controls ^
     -cp bin ^
     ar.edu.unlu.chatmvc.aplicacion.AplicacionCliente

pause

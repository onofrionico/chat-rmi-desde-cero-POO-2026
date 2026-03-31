@echo off
REM ============================================================
REM Inicia el SERVIDOR del chat RMI (sin interfaz grafica)
REM Ejecutar PRIMERO, antes que el cliente.
REM ============================================================

echo Iniciando servidor Chat RMI-MVC...
echo Para detenerlo: cerrar esta ventana o presionar Ctrl+C

java -cp bin ar.edu.unlu.chatmvc.aplicacion.AplicacionServidor

pause

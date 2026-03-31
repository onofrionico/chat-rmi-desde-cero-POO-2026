@echo off
REM ============================================================
REM Script de compilacion - Chat RMI-MVC con JavaFX (Windows)
REM ============================================================
REM Edita JAVAFX_LIB con la ruta a tu JavaFX SDK
REM ============================================================

SET JAVAFX_LIB=C:\javafx-sdk-17\lib

IF NOT EXIST "%JAVAFX_LIB%" (
    echo ERROR: No se encontro JavaFX en: %JAVAFX_LIB%
    echo Por favor edita la variable JAVAFX_LIB en este archivo.
    pause
    exit /b 1
)

IF NOT EXIST bin mkdir bin

echo Compilando Chat RMI-MVC JavaFX...

REM Compilamos en orden: primero modelo y vista (interfaces), luego el resto
javac --module-path "%JAVAFX_LIB%" ^
      --add-modules javafx.controls ^
      -d bin ^
      src\ar\edu\unlu\chatmvc\modelo\Evento.java ^
      src\ar\edu\unlu\chatmvc\modelo\Mensaje.java ^
      src\ar\edu\unlu\chatmvc\vista\IVistaRemota.java ^
      src\ar\edu\unlu\chatmvc\modelo\IModeloRemoto.java ^
      src\ar\edu\unlu\chatmvc\modelo\Modelo.java ^
      src\ar\edu\unlu\chatmvc\controlador\IControlador.java ^
      src\ar\edu\unlu\chatmvc\vista\VentanaChat.java ^
      src\ar\edu\unlu\chatmvc\vista\AdaptadorVistaRemota.java ^
      src\ar\edu\unlu\chatmvc\vista\VentanaLogin.java ^
      src\ar\edu\unlu\chatmvc\controlador\Controlador.java ^
      src\ar\edu\unlu\chatmvc\servidor\ServidorChat.java ^
      src\ar\edu\unlu\chatmvc\aplicacion\AplicacionServidor.java ^
      src\ar\edu\unlu\chatmvc\aplicacion\AplicacionCliente.java

IF %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacion exitosa!
    echo Ejecuta primero: iniciar-servidor.bat
    echo Luego ejecuta:   iniciar-cliente.bat
) ELSE (
    echo.
    echo Error en la compilacion. Revisa los mensajes de error arriba.
)
pause

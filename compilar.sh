#!/bin/bash
# ============================================================
# Script de compilacion - Chat RMI-MVC con JavaFX (Linux/Mac)
# ============================================================

JAVAFX_LIB=/opt/javafx-sdk-17/lib

mkdir -p bin

echo "Compilando Chat RMI-MVC JavaFX..."

javac --module-path "$JAVAFX_LIB" \
      --add-modules javafx.controls \
      -d bin \
      src/ar/edu/unlu/chatmvc/modelo/Evento.java \
      src/ar/edu/unlu/chatmvc/modelo/Mensaje.java \
      src/ar/edu/unlu/chatmvc/vista/IVistaRemota.java \
      src/ar/edu/unlu/chatmvc/modelo/IModeloRemoto.java \
      src/ar/edu/unlu/chatmvc/modelo/Modelo.java \
      src/ar/edu/unlu/chatmvc/controlador/IControlador.java \
      src/ar/edu/unlu/chatmvc/vista/VentanaChat.java \
      src/ar/edu/unlu/chatmvc/vista/AdaptadorVistaRemota.java \
      src/ar/edu/unlu/chatmvc/vista/VentanaLogin.java \
      src/ar/edu/unlu/chatmvc/controlador/Controlador.java \
      src/ar/edu/unlu/chatmvc/servidor/ServidorChat.java \
      src/ar/edu/unlu/chatmvc/aplicacion/AplicacionServidor.java \
      src/ar/edu/unlu/chatmvc/aplicacion/AplicacionCliente.java

if [ $? -eq 0 ]; then
    echo "Compilacion exitosa!"
    echo "Ejecuta primero: ./iniciar-servidor.sh"
    echo "Luego ejecuta:   ./iniciar-cliente.sh"
fi

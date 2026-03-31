#!/bin/bash
JAVAFX_LIB=/opt/javafx-sdk-17/lib

java --module-path "$JAVAFX_LIB" \
     --add-modules javafx.controls \
     -cp bin \
     ar.edu.unlu.chatmvc.aplicacion.AplicacionCliente

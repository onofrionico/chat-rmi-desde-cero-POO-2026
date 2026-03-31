package ar.edu.unlu.chatmvc.aplicacion;

import ar.edu.unlu.chatmvc.controlador.Controlador;
import ar.edu.unlu.chatmvc.modelo.IModeloRemoto;
import ar.edu.unlu.chatmvc.servidor.ServidorChat;
import ar.edu.unlu.chatmvc.vista.VentanaLogin;
import javafx.application.Application;
import javafx.stage.Stage;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Punto de entrada de la aplicacion CLIENTE del chat RMI-MVC.
 *
 * Cada vez que se ejecuta este programa se abre UNA ventana de chat
 * para UN usuario. Para simular multiples usuarios se puede ejecutar
 * este programa varias veces (en la misma maquina o en maquinas distintas).
 *
 * Para conectarse al servidor en otra maquina, cambia HOST_SERVIDOR
 * por la IP de esa maquina. Ejemplo: "192.168.1.100"
 */
public class AplicacionCliente extends Application {

    /**
     * Direccion IP o hostname del servidor RMI.
     * Cambiar si el servidor no esta en la misma maquina.
     */
    private static final String HOST_SERVIDOR = "localhost";

    @Override
    public void start(Stage primaryStage) throws Exception {
        IModeloRemoto modelo = obtenerModeloRemoto();

        Controlador controlador = new Controlador(modelo);
        VentanaLogin ventanaLogin = new VentanaLogin(controlador);
        controlador.setVentanaLogin(ventanaLogin);
        ventanaLogin.show();
    }

    /**
     * Se conecta al RMI Registry del servidor y obtiene la referencia
     * remota al Modelo.
     *
     * @return Referencia remota al IModeloRemoto del servidor.
     * @throws Exception Si no se puede conectar al servidor.
     */
    private IModeloRemoto obtenerModeloRemoto() throws Exception {
        try {
            Registry registro = LocateRegistry.getRegistry(HOST_SERVIDOR, ServidorChat.PUERTO_RMI);
            IModeloRemoto modelo = (IModeloRemoto) registro.lookup(ServidorChat.NOMBRE_SERVICIO);
            System.out.println("Conectado al servidor en: " + HOST_SERVIDOR + ":" + ServidorChat.PUERTO_RMI);
            return modelo;
        } catch (Exception e) {
            throw new Exception(
                "No se pudo conectar al servidor en " + HOST_SERVIDOR + ":" + ServidorChat.PUERTO_RMI + ".\n" +
                "Asegurate de que el servidor este corriendo primero.\n" +
                "Error: " + e.getMessage()
            );
        }
    }

    /**
     * Metodo main: punto de entrada del programa cliente.
     */
    public static void main(String[] args) {
        launch(args);
    }
}

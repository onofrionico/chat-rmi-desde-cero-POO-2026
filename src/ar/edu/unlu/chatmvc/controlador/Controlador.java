package ar.edu.unlu.chatmvc.controlador;

import ar.edu.unlu.chatmvc.modelo.IModeloRemoto;
import ar.edu.unlu.chatmvc.modelo.Mensaje;
import ar.edu.unlu.chatmvc.vista.AdaptadorVistaRemota;
import ar.edu.unlu.chatmvc.vista.VentanaChat;
import ar.edu.unlu.chatmvc.vista.VentanaLogin;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador del lado del cliente en el patron RMI-MVC.
 *
 * Esta clase cumple el mismo rol que el Controlador del ejemplo MVC local,
 * pero trabaja con un Modelo remoto (IModeloRemoto). Todas las llamadas al
 * modelo se hacen a traves de RMI y pueden lanzar RemoteException.
 *
 * El Controlador se encarga de:
 *   1. Crear el AdaptadorVistaRemota y registrarlo en el servidor.
 *   2. Manejar las excepciones de red sin que la Vista las vea.
 *   3. Gestionar la navegacion entre VentanaLogin y VentanaChat.
 */
public class Controlador implements IControlador {

    private IModeloRemoto modelo;
    private VentanaLogin ventanaLogin;
    private VentanaChat ventanaChat;
    private AdaptadorVistaRemota adaptador;
    private String nombreUsuarioActual;

    /**
     * @param modelo Referencia al modelo remoto obtenida del RMI Registry.
     */
    public Controlador(IModeloRemoto modelo) {
        this.modelo = modelo;
    }

    public void setVentanaLogin(VentanaLogin ventanaLogin) {
        this.ventanaLogin = ventanaLogin;
    }

    // -------------------------------------------------------------------------
    // Implementacion de IControlador
    // -------------------------------------------------------------------------

    @Override
    public void conectarUsuario(String nombre) {
        try {
            // Creamos la VentanaChat y su adaptador RMI
            ventanaChat = new VentanaChat(this, nombre);
            adaptador = new AdaptadorVistaRemota(ventanaChat);

            // Registramos el adaptador en el servidor como callback
            modelo.conectarUsuario(nombre, adaptador);

            // Si llego hasta aqui, la conexion fue exitosa
            nombreUsuarioActual = nombre;
            ventanaChat.show();
            ventanaLogin.hide();

        } catch (RemoteException e) {
            ventanaChat = null;
            adaptador = null;
            ventanaLogin.mostrarError("Error de red: " + e.getMessage());
        } catch (Exception e) {
            ventanaChat = null;
            adaptador = null;
            ventanaLogin.mostrarError(e.getMessage());
        }
    }

    @Override
    public void desconectarUsuario() {
        if (nombreUsuarioActual == null) {
            return;
        }
        try {
            modelo.desconectarUsuario(nombreUsuarioActual);
        } catch (RemoteException e) {
            System.err.println("Error de red al desconectar: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al desconectar: " + e.getMessage());
        } finally {
            // Independientemente del error, cerramos la ventana local
            if (ventanaChat != null) {
                ventanaChat.close();
                ventanaChat = null;
            }
            adaptador = null;
            nombreUsuarioActual = null;
            ventanaLogin.limpiar();
            ventanaLogin.show();
        }
    }

    @Override
    public void enviarMensaje(String contenido) {
        if (nombreUsuarioActual == null) {
            return;
        }
        try {
            modelo.enviarMensaje(nombreUsuarioActual, contenido);
        } catch (RemoteException e) {
            System.err.println("Error de red al enviar mensaje: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al enviar mensaje: " + e.getMessage());
        }
    }

    @Override
    public List<Mensaje> getMensajes() {
        try {
            return modelo.getMensajes();
        } catch (RemoteException e) {
            System.err.println("Error de red al obtener mensajes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<String> getUsuariosConectados() {
        try {
            return modelo.getUsuariosConectados();
        } catch (RemoteException e) {
            System.err.println("Error de red al obtener usuarios: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}

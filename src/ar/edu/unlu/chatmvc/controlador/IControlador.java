package ar.edu.unlu.chatmvc.controlador;

import ar.edu.unlu.chatmvc.modelo.Mensaje;

import java.util.List;

/**
 * Interfaz del Controlador del lado del cliente.
 *
 * Identica al IControlador del ejemplo MVC local: la Vista no sabe si
 * detras hay un Modelo local o un Modelo remoto. Esto demuestra una de
 * las ventajas del patron MVC: se puede cambiar la implementacion del
 * backend sin modificar la interfaz grafica.
 */
public interface IControlador {

    /** Solicita conectar al usuario al servidor de chat. */
    void conectarUsuario(String nombre);

    /** Solicita desconectar al usuario actual del servidor. */
    void desconectarUsuario();

    /** Solicita enviar un mensaje al chat. */
    void enviarMensaje(String contenido);

    /** Retorna el historial de mensajes (pedido al servidor via RMI). */
    List<Mensaje> getMensajes();

    /** Retorna la lista de usuarios conectados (pedido al servidor via RMI). */
    List<String> getUsuariosConectados();
}

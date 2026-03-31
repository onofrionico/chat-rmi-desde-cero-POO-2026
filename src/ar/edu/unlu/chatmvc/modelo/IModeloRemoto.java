package ar.edu.unlu.chatmvc.modelo;

import ar.edu.unlu.chatmvc.vista.IVistaRemota;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interfaz remota del Modelo para el patron RMI-MVC.
 *
 * Al extender java.rmi.Remote, Java sabe que esta interfaz puede ser
 * usada para llamadas a metodos remotos (RMI = Remote Method Invocation).
 *
 * Cada metodo debe declarar "throws RemoteException" porque cualquier
 * llamada remota puede fallar por problemas de red.
 *
 * Diferencia con el IModelo del ejemplo no-RMI:
 *   - En lugar de IObservador, usa IVistaRemota (que tambien es Remote).
 *   - El cliente pasa su referencia remota (IVistaRemota) al conectarse.
 *   - El servidor llama de vuelta al cliente usando esa referencia.
 */
public interface IModeloRemoto extends Remote {

    /**
     * Conecta un usuario al chat y registra su vista para recibir callbacks.
     *
     * @param nombre Nombre del usuario.
     * @param vista  Referencia remota a la vista del cliente (para callbacks).
     * @throws RemoteException Si hay un problema de red.
     * @throws Exception       Si el nombre esta vacio o ya existe.
     */
    void conectarUsuario(String nombre, IVistaRemota vista) throws RemoteException, Exception;

    /**
     * Desconecta un usuario del chat.
     *
     * @param nombre Nombre del usuario a desconectar.
     * @throws RemoteException Si hay un problema de red.
     * @throws Exception       Si el usuario no estaba conectado.
     */
    void desconectarUsuario(String nombre) throws RemoteException, Exception;

    /**
     * Envia un mensaje al chat.
     *
     * @param nombre    Nombre del usuario que envia.
     * @param contenido Texto del mensaje.
     * @throws RemoteException Si hay un problema de red.
     * @throws Exception       Si el usuario no esta conectado o el mensaje esta vacio.
     */
    void enviarMensaje(String nombre, String contenido) throws RemoteException, Exception;

    /**
     * Retorna el historial completo de mensajes del chat.
     * Los objetos Mensaje viajan por la red, por eso Mensaje implementa Serializable.
     *
     * @throws RemoteException Si hay un problema de red.
     */
    List<Mensaje> getMensajes() throws RemoteException;

    /**
     * Retorna la lista de nombres de usuarios actualmente conectados.
     *
     * @throws RemoteException Si hay un problema de red.
     */
    List<String> getUsuariosConectados() throws RemoteException;
}

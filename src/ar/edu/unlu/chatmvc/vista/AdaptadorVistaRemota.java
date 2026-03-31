package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.modelo.Evento;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Adaptador que permite a VentanaChat recibir callbacks del servidor RMI.
 *
 * PROBLEMA: VentanaChat extiende Stage (de JavaFX) para poder ser una ventana.
 * Pero para recibir llamadas remotas del servidor, necesitamos extender
 * UnicastRemoteObject. Java no permite extender dos clases a la vez.
 *
 * SOLUCION - Patron Adaptador:
 * Creamos esta clase separada que:
 *   1. Extiende UnicastRemoteObject (puede recibir llamadas remotas).
 *   2. Implementa IVistaRemota (el servidor conoce esta interfaz).
 *   3. Tiene una referencia a VentanaChat para delegarle las notificaciones.
 *
 * Cuando el servidor llama a adaptador.actualizar(evento), esta clase
 * simplemente se lo pasa a VentanaChat.
 *
 * Esto tambien es un ejemplo del principio de Composicion sobre Herencia.
 */
public class AdaptadorVistaRemota extends UnicastRemoteObject implements IVistaRemota {

    private VentanaChat ventanaChat;

    /**
     * @param ventanaChat La ventana de chat a la que se le delegaran las notificaciones.
     * @throws RemoteException Requerido por UnicastRemoteObject.
     */
    public AdaptadorVistaRemota(VentanaChat ventanaChat) throws RemoteException {
        this.ventanaChat = ventanaChat;
    }

    /**
     * Recibe el callback del servidor y lo delega a VentanaChat.
     *
     * NOTA: Este metodo es llamado desde un hilo RMI (no el hilo de JavaFX).
     * Por eso VentanaChat usa Platform.runLater() para actualizar la UI
     * de forma segura.
     */
    @Override
    public void actualizar(Evento evento) throws RemoteException {
        ventanaChat.recibirActualizacion(evento);
    }
}

package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.modelo.Evento;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interfaz remota de la Vista para el patron RMI-MVC.
 *
 * Esta interfaz permite que el SERVIDOR (Modelo) llame de vuelta al CLIENTE
 * (Vista) cuando hay cambios en el estado del chat. Esto se llama "callback".
 *
 * Flujo de un callback:
 *   1. El cliente se conecta y pasa su IVistaRemota al servidor.
 *   2. Cuando alguien envia un mensaje, el servidor llama a:
 *      vista.actualizar(Evento.NUEVO_MENSAJE)
 *      en cada cliente registrado.
 *   3. El cliente recibe la llamada y refresca su interfaz grafica.
 *
 * Como el servidor llama al cliente desde un hilo diferente al hilo de
 * JavaFX, la implementacion de actualizar() debe usar Platform.runLater()
 * para actualizar la interfaz grafica de forma segura.
 */
public interface IVistaRemota extends Remote {

    /**
     * El servidor llama a este metodo para notificar al cliente que el
     * estado del modelo cambio.
     *
     * @param evento El tipo de cambio ocurrido.
     * @throws RemoteException Si hay un problema de red durante el callback.
     */
    void actualizar(Evento evento) throws RemoteException;
}

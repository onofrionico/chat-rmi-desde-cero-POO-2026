package ar.edu.unlu.chatmvc.modelo;

import ar.edu.unlu.chatmvc.vista.IVistaRemota;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion remota del Modelo del chat.
 *
 * Extiende UnicastRemoteObject para poder ser exportado como objeto remoto
 * por RMI. Esto significa que los clientes pueden llamar sus metodos desde
 * otras maquinas como si fueran llamadas a metodos locales.
 *
 * En lugar de una lista de IObservador (como en el ejemplo MVC local),
 * esta clase mantiene una lista de IVistaRemota: referencias remotas a las
 * vistas de cada cliente conectado.
 *
 * Cuando el estado cambia, el Modelo llama a vista.actualizar(evento) en
 * cada cliente. Si un cliente se desconecto sin avisar, ignoramos el error
 * de red para no interrumpir al resto de los usuarios.
 */
public class Modelo extends UnicastRemoteObject implements IModeloRemoto {

    private List<String> nombres;
    private List<IVistaRemota> vistas;
    private List<Mensaje> mensajes;

    /**
     * El constructor debe declarar "throws RemoteException" porque
     * UnicastRemoteObject.exportObject() puede lanzar esa excepcion.
     */
    public Modelo() throws RemoteException {
        this.nombres = new ArrayList<>();
        this.vistas = new ArrayList<>();
        this.mensajes = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Notificacion de vistas (equivalente al patron Observer, version RMI)
    // -------------------------------------------------------------------------

    /**
     * Notifica a todas las vistas registradas que el estado cambio.
     * Si una vista no responde (cliente desconectado abruptamente),
     * se registra el error pero se continua notificando a las demas.
     */
    private void notificarVistas(Evento evento) {
        for (int i = 0; i < vistas.size(); i++) {
            try {
                vistas.get(i).actualizar(evento);
            } catch (RemoteException e) {
                System.err.println("Advertencia: No se pudo notificar a la vista " + i
                        + ". Posible cliente desconectado: " + e.getMessage());
            }
        }
    }

    // -------------------------------------------------------------------------
    // Operaciones del chat
    // -------------------------------------------------------------------------

    @Override
    public synchronized void conectarUsuario(String nombre, IVistaRemota vista)
            throws RemoteException, Exception {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("El nombre de usuario no puede estar vacio.");
        }
        if (nombres.contains(nombre)) {
            throw new Exception("El usuario '" + nombre + "' ya esta conectado.");
        }

        nombres.add(nombre);
        vistas.add(vista);
        mensajes.add(new Mensaje("Sistema", nombre + " se ha conectado al chat."));
        System.out.println("[Servidor] Usuario conectado: " + nombre);
        notificarVistas(Evento.USUARIO_CONECTADO);
    }

    @Override
    public synchronized void desconectarUsuario(String nombre)
            throws RemoteException, Exception {

        int indice = nombres.indexOf(nombre);
        if (indice == -1) {
            throw new Exception("El usuario '" + nombre + "' no estaba conectado.");
        }

        nombres.remove(indice);
        vistas.remove(indice);
        mensajes.add(new Mensaje("Sistema", nombre + " se ha desconectado del chat."));
        System.out.println("[Servidor] Usuario desconectado: " + nombre);
        notificarVistas(Evento.USUARIO_DESCONECTADO);
    }

    @Override
    public synchronized void enviarMensaje(String nombre, String contenido)
            throws RemoteException, Exception {

        if (!nombres.contains(nombre)) {
            throw new Exception("El usuario '" + nombre + "' no esta conectado.");
        }
        if (contenido == null || contenido.trim().isEmpty()) {
            throw new Exception("El mensaje no puede estar vacio.");
        }

        mensajes.add(new Mensaje(nombre, contenido));
        notificarVistas(Evento.NUEVO_MENSAJE);
    }

    // -------------------------------------------------------------------------
    // Consultas de estado
    // -------------------------------------------------------------------------

    @Override
    public synchronized List<Mensaje> getMensajes() throws RemoteException {
        return new ArrayList<>(mensajes);
    }

    @Override
    public synchronized List<String> getUsuariosConectados() throws RemoteException {
        return new ArrayList<>(nombres);
    }
}

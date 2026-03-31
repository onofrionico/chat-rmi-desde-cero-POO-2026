package ar.edu.unlu.chatmvc.servidor;

import ar.edu.unlu.chatmvc.modelo.IModeloRemoto;
import ar.edu.unlu.chatmvc.modelo.Modelo;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Clase utilitaria que inicia el servidor RMI del chat.
 *
 * Responsabilidades:
 *   1. Crear una instancia del Modelo (objeto remoto).
 *   2. Iniciar el RMI Registry en un puerto especifico.
 *   3. Registrar el Modelo en el Registry con un nombre conocido.
 *   4. Esperar conexiones de clientes.
 *
 * El RMI Registry actua como una "guia telefonica": los clientes buscan
 * el servicio por nombre ("ChatServidor") y obtienen una referencia remota
 * con la que pueden llamar metodos del Modelo.
 *
 * Arquitectura RMI:
 *
 *   [Cliente A]  ---RMI---> [Servidor]
 *   [Cliente B]  ---RMI--->  Modelo (en el servidor)
 *   [Cliente C]  ---RMI--->  |
 *                            | --callback--> [Vista Cliente A]
 *                            | --callback--> [Vista Cliente B]
 *                            | --callback--> [Vista Cliente C]
 */
public class ServidorChat {

    /** Puerto donde escucha el RMI Registry. Valor estandar de RMI. */
    public static final int PUERTO_RMI = 1099;

    /** Nombre con el que se registra el Modelo en el RMI Registry. */
    public static final String NOMBRE_SERVICIO = "ChatServidor";

    /**
     * Inicia el servidor RMI del chat.
     *
     * @throws RemoteException       Si ocurre un error al exportar el objeto remoto.
     * @throws AlreadyBoundException Si el nombre ya esta registrado en el Registry.
     */
    public static void iniciar() throws RemoteException, AlreadyBoundException {
        // 1. Crear el Modelo remoto
        IModeloRemoto modelo = new Modelo();

        // 2. Crear el RMI Registry en el puerto indicado
        //    (equivale a ejecutar "rmiregistry 1099" desde la consola)
        Registry registro = LocateRegistry.createRegistry(PUERTO_RMI);

        // 3. Registrar el Modelo con el nombre "ChatServidor"
        registro.bind(NOMBRE_SERVICIO, modelo);

        System.out.println("=================================================");
        System.out.println(" Servidor Chat RMI iniciado.");
        System.out.println(" Puerto: " + PUERTO_RMI);
        System.out.println(" Servicio registrado como: " + NOMBRE_SERVICIO);
        System.out.println(" Esperando conexiones de clientes...");
        System.out.println("=================================================");
    }
}

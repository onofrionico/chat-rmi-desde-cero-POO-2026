package ar.edu.unlu.chatmvc.aplicacion;

import ar.edu.unlu.chatmvc.servidor.ServidorChat;

/**
 * Punto de entrada de la aplicacion SERVIDOR del chat RMI-MVC.
 *
 * Para probar el ejemplo completo:
 *   1. Ejecutar PRIMERO este programa (el servidor).
 *   2. Luego ejecutar AplicacionCliente en UNA O MAS consolas/computadoras.
 *
 * El servidor NO tiene interfaz grafica: corre en la consola y espera
 * conexiones de clientes indefinidamente.
 *
 * Si el servidor y los clientes corren en distintas maquinas, hay que
 * cambiar el HOST en AplicacionCliente.java con la IP del servidor.
 */
public class AplicacionServidor {

    public static void main(String[] args) {
        try {
            ServidorChat.iniciar();

            // El servidor queda esperando indefinidamente.
            // El hilo principal no termina porque el Registry de RMI
            // mantiene hilos activos en segundo plano.

        } catch (Exception e) {
            System.err.println("Error fatal al iniciar el servidor:");
            System.err.println(e.getMessage());
            System.err.println();
            System.err.println("Causas comunes:");
            System.err.println("  - El puerto 1099 ya esta en uso (hay otro servidor corriendo).");
            System.err.println("  - No hay permisos para abrir el puerto.");
            e.printStackTrace();
        }
    }
}

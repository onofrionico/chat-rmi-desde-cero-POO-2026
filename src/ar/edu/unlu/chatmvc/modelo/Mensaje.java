package ar.edu.unlu.chatmvc.modelo;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa un mensaje enviado en el chat.
 *
 * IMPORTANTE: En el ejemplo RMI, los objetos Mensaje viajan por la red cuando
 * el cliente llama a modelo.getMensajes(). Por eso esta clase debe implementar
 * Serializable: Java necesita "serializar" (convertir a bytes) el objeto para
 * enviarlo por la red, y "deserializarlo" al recibirlo.
 */
public class Mensaje implements Serializable {

    // serialVersionUID es requerido por Serializable para control de versiones
    private static final long serialVersionUID = 1L;

    private String autor;
    private String contenido;
    private LocalTime hora;

    /**
     * Crea un nuevo mensaje registrando automaticamente la hora actual.
     *
     * @param autor     Nombre del usuario que envia el mensaje.
     * @param contenido Texto del mensaje.
     */
    public Mensaje(String autor, String contenido) {
        this.autor = autor;
        this.contenido = contenido;
        this.hora = LocalTime.now();
    }

    public String getAutor() {
        return autor;
    }

    public String getContenido() {
        return contenido;
    }

    public LocalTime getHora() {
        return hora;
    }

    /**
     * Retorna una representacion legible del mensaje con formato:
     * [HH:mm] Autor: Contenido
     */
    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        return "[" + hora.format(formato) + "] " + autor + ": " + contenido;
    }
}

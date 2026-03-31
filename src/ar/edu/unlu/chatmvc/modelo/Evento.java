package ar.edu.unlu.chatmvc.modelo;

import java.io.Serializable;

/**
 * Enumera los eventos que el Modelo puede generar para notificar a sus observadores.
 *
 * IMPORTANTE: En el ejemplo RMI, este enum viaja por la red (es un argumento
 * del metodo remoto actualizar()). Por eso debe implementar Serializable.
 * Los enums en Java son Serializable por defecto, asi que no hace falta
 * declararlo explicitamente, pero se documenta aqui para que quede claro.
 */
public enum Evento implements Serializable {

    /** Se agrego un nuevo mensaje al chat. */
    NUEVO_MENSAJE,

    /** Un usuario se conecto exitosamente al chat. */
    USUARIO_CONECTADO,

    /** Un usuario se desconecto del chat. */
    USUARIO_DESCONECTADO
}
